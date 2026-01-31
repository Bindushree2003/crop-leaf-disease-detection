package com.crophealth.service;

import com.crophealth.model.AnalysisHistory;
import com.crophealth.model.AnalysisResult;
import com.crophealth.model.AnalysisResult.ImageFeatures;
import com.crophealth.model.Disease;
import com.crophealth.repository.AnalysisHistoryRepository;
import com.crophealth.repository.DiseaseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * Service for detecting crop diseases from leaf images.
 * Uses image processing and rule-based classification to match
 * extracted features against known disease patterns.
 * 
 * @author Bindushree G
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class DiseaseDetectionService {

    private final ImageProcessingService imageProcessingService;
    private final DiseaseRepository diseaseRepository;
    private final AnalysisHistoryRepository analysisHistoryRepository;

    @Value("${app.upload.dir:uploads/images}")
    private String uploadDir;

    // Thresholds for disease detection
    private static final double HEALTHY_THRESHOLD = 10.0; // Max affected area % for healthy
    private static final double CONFIDENCE_THRESHOLD = 60.0; // Minimum confidence for detection

    /**
     * Analyzes a leaf image and detects potential diseases.
     * 
     * @param imageFile The uploaded leaf image
     * @param cropType The type of crop (e.g., "tomato", "potato")
     * @return AnalysisResult containing detection results and recommendations
     */
    @Transactional
    public AnalysisResult analyzeImage(MultipartFile imageFile, String cropType) throws IOException {
        long startTime = System.currentTimeMillis();
        log.info("Starting disease analysis for crop type: {}", cropType);

        // Step 1: Save the uploaded image
        String imagePath = imageProcessingService.saveImage(imageFile, uploadDir);

        // Step 2: Extract image features
        ImageFeatures features = imageProcessingService.extractFeatures(imageFile);
        log.debug("Extracted features - Hue: {}, Saturation: {}, Affected Area: {}%",
                features.getAverageHue(), features.getAverageSaturation(), features.getAffectedAreaPercentage());

        // Step 3: Check if leaf appears healthy
        if (features.getAffectedAreaPercentage() < HEALTHY_THRESHOLD) {
            long processingTime = System.currentTimeMillis() - startTime;
            AnalysisResult result = AnalysisResult.healthy(cropType, features, processingTime);
            saveAnalysisHistory(imagePath, imageFile.getOriginalFilename(), cropType, null, 
                    95.0, AnalysisHistory.Severity.NONE, processingTime);
            return result;
        }

        // Step 4: Find matching diseases
        List<Disease> candidateDiseases = diseaseRepository.findByCropTypeIgnoreCase(cropType);
        if (candidateDiseases.isEmpty()) {
            candidateDiseases = diseaseRepository.findAll(); // Fallback to all diseases
        }

        // Step 5: Match features against disease patterns
        Disease bestMatch = null;
        double bestConfidence = 0;

        for (Disease disease : candidateDiseases) {
            double confidence = calculateMatchConfidence(features, disease);
            log.debug("Disease '{}' match confidence: {}%", disease.getName(), confidence);
            
            if (confidence > bestConfidence && confidence >= CONFIDENCE_THRESHOLD) {
                bestConfidence = confidence;
                bestMatch = disease;
            }
        }

        long processingTime = System.currentTimeMillis() - startTime;

        // Step 6: Build result
        if (bestMatch == null) {
            log.info("No confident disease match found. Reporting as potentially healthy or unknown.");
            AnalysisResult result = AnalysisResult.healthy(cropType, features, processingTime);
            saveAnalysisHistory(imagePath, imageFile.getOriginalFilename(), cropType, null,
                    50.0, AnalysisHistory.Severity.LOW, processingTime);
            return result;
        }

        // Determine severity based on affected area
        AnalysisHistory.Severity severity = determineSeverity(features.getAffectedAreaPercentage());

        AnalysisResult result = AnalysisResult.builder()
                .diseaseName(bestMatch.getName())
                .cropType(cropType)
                .confidence(bestConfidence)
                .severity(severity)
                .symptoms(parseSymptoms(bestMatch.getSymptoms()))
                .treatment(bestMatch.getTreatment())
                .preventionTips(parsePrevention(bestMatch.getPrevention()))
                .extractedFeatures(features)
                .processingTimeMs(processingTime)
                .healthy(false)
                .build();

        // Save to history
        saveAnalysisHistory(imagePath, imageFile.getOriginalFilename(), cropType, bestMatch,
                bestConfidence, severity, processingTime);

        log.info("Disease detected: {} with {}% confidence", bestMatch.getName(), bestConfidence);
        return result;
    }

    /**
     * Calculates confidence score for disease match based on feature comparison.
     */
    private double calculateMatchConfidence(ImageFeatures features, Disease disease) {
        double confidence = 0;
        int factors = 0;

        // Check color range match
        if (disease.getMinHue() != null && disease.getMaxHue() != null) {
            double hue = features.getAverageHue();
            if (hue >= disease.getMinHue() && hue <= disease.getMaxHue()) {
                confidence += 30;
            } else {
                // Partial match based on proximity
                double hueDiff = Math.min(
                        Math.abs(hue - disease.getMinHue()),
                        Math.abs(hue - disease.getMaxHue())
                );
                confidence += Math.max(0, 30 - hueDiff);
            }
            factors++;
        }

        // Check saturation range match
        if (disease.getMinSaturation() != null && disease.getMaxSaturation() != null) {
            double saturation = features.getAverageSaturation();
            if (saturation >= disease.getMinSaturation() && saturation <= disease.getMaxSaturation()) {
                confidence += 25;
            } else {
                double satDiff = Math.min(
                        Math.abs(saturation - disease.getMinSaturation()),
                        Math.abs(saturation - disease.getMaxSaturation())
                );
                confidence += Math.max(0, 25 - satDiff / 2);
            }
            factors++;
        }

        // Check texture patterns
        if (disease.getTexturePattern() != null) {
            // High contrast often indicates lesions/spots
            if (features.getTextureContrast() > 20) {
                confidence += 20;
            }
            factors++;
        }

        // Affected area contributes to confidence
        int affectedArea = features.getAffectedAreaPercentage();
        if (affectedArea > 10 && affectedArea < 80) {
            confidence += 25; // Typical disease range
        } else if (affectedArea >= 80) {
            confidence += 15; // Severe case
        }
        factors++;

        // Normalize confidence to percentage
        return factors > 0 ? Math.min(confidence, 98) : 50;
    }

    /**
     * Determines disease severity based on affected area percentage.
     */
    private AnalysisHistory.Severity determineSeverity(int affectedPercentage) {
        if (affectedPercentage < 10) return AnalysisHistory.Severity.NONE;
        if (affectedPercentage < 25) return AnalysisHistory.Severity.LOW;
        if (affectedPercentage < 50) return AnalysisHistory.Severity.MODERATE;
        if (affectedPercentage < 75) return AnalysisHistory.Severity.HIGH;
        return AnalysisHistory.Severity.SEVERE;
    }

    /**
     * Parses symptoms string into list.
     */
    private List<String> parseSymptoms(String symptoms) {
        if (symptoms == null || symptoms.isEmpty()) {
            return List.of("Visible discoloration on leaves");
        }
        return Arrays.asList(symptoms.split(";"));
    }

    /**
     * Parses prevention tips string into list.
     */
    private List<String> parsePrevention(String prevention) {
        if (prevention == null || prevention.isEmpty()) {
            return List.of(
                    "Ensure proper drainage",
                    "Avoid overhead watering",
                    "Remove infected plant material"
            );
        }
        return Arrays.asList(prevention.split(";"));
    }

    /**
     * Saves analysis record to database for history tracking.
     */
    private void saveAnalysisHistory(String imagePath, String originalFilename, String cropType,
                                     Disease disease, double confidence, 
                                     AnalysisHistory.Severity severity, long processingTime) {
        AnalysisHistory history = new AnalysisHistory();
        history.setImagePath(imagePath);
        history.setOriginalFilename(originalFilename);
        history.setCropType(cropType);
        history.setDetectedDisease(disease);
        history.setConfidence(confidence);
        history.setSeverity(severity);
        history.setProcessingTimeMs(processingTime);
        
        analysisHistoryRepository.save(history);
        log.debug("Analysis history saved with ID: {}", history.getId());
    }

    /**
     * Retrieves all diseases from database.
     */
    public List<Disease> getAllDiseases() {
        return diseaseRepository.findAll();
    }

    /**
     * Retrieves disease by ID.
     */
    public Disease getDiseaseById(Long id) {
        return diseaseRepository.findById(id).orElse(null);
    }

    /**
     * Retrieves analysis history.
     */
    public List<AnalysisHistory> getAnalysisHistory() {
        return analysisHistoryRepository.findAll();
    }

    /**
     * Retrieves specific analysis by ID.
     */
    public AnalysisHistory getAnalysisById(Long id) {
        return analysisHistoryRepository.findById(id).orElse(null);
    }
}
