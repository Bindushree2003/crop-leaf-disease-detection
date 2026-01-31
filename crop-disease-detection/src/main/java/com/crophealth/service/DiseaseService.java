package com.crophealth.service;

import com.crophealth.model.AnalysisRecord;
import com.crophealth.model.Disease;
import com.crophealth.repository.AnalysisRepository;
import com.crophealth.repository.DiseaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.*;

/**
 * Disease Service - Business logic for disease detection
 * 
 * @author Bindushree G
 */
@Service
public class DiseaseService {

    @Autowired
    private DiseaseRepository diseaseRepository;

    @Autowired
    private AnalysisRepository analysisRepository;

    /**
     * Get all diseases from database
     */
    public List<Disease> getAllDiseases() {
        return diseaseRepository.findAll();
    }

    /**
     * Get disease by ID
     */
    public Disease getDiseaseById(Long id) {
        return diseaseRepository.findById(id).orElse(null);
    }

    /**
     * Search diseases by keyword
     */
    public List<Disease> searchDiseases(String keyword) {
        return diseaseRepository.findByNameContainingIgnoreCase(keyword);
    }

    /**
     * Get diseases by crop type
     */
    public List<Disease> getDiseasesByCrop(String cropType) {
        return diseaseRepository.findByCropType(cropType);
    }

    /**
     * Get all crop types
     */
    public List<String> getAllCropTypes() {
        return diseaseRepository.findAllCropTypes();
    }

    /**
     * Analyze uploaded image and detect disease
     */
    public Map<String, Object> analyzeImage(MultipartFile file) {
        Map<String, Object> result = new HashMap<>();

        try {
            // Read the uploaded image
            BufferedImage image = ImageIO.read(file.getInputStream());

            if (image == null) {
                result.put("success", false);
                result.put("message", "Invalid image file");
                return result;
            }

            // Extract image features (color analysis)
            Map<String, Double> features = extractImageFeatures(image);

            // Detect disease based on features
            Disease detectedDisease = detectDisease(features);

            // Calculate confidence score
            double confidenceScore = calculateConfidence(features);

            // Save analysis record
            AnalysisRecord record = new AnalysisRecord(
                file.getOriginalFilename(),
                detectedDisease.getName(),
                confidenceScore
            );
            analysisRepository.save(record);

            // Prepare result
            result.put("success", true);
            result.put("disease", detectedDisease);
            result.put("confidence", confidenceScore);
            result.put("features", features);

        } catch (IOException e) {
            result.put("success", false);
            result.put("message", "Error processing image: " + e.getMessage());
        }

        return result;
    }

    /**
     * Extract color features from image
     */
    private Map<String, Double> extractImageFeatures(BufferedImage image) {
        Map<String, Double> features = new HashMap<>();

        int width = image.getWidth();
        int height = image.getHeight();
        int totalPixels = width * height;

        long totalRed = 0;
        long totalGreen = 0;
        long totalBrown = 0;
        long totalYellow = 0;

        // Analyze each pixel
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = image.getRGB(x, y);

                int red = (rgb >> 16) & 0xFF;
                int green = (rgb >> 8) & 0xFF;
                int blue = rgb & 0xFF;

                // Count green pixels (healthy leaf)
                if (green > red && green > blue && green > 100) {
                    totalGreen++;
                }

                // Count brown pixels (disease indicator)
                if (red > 100 && green > 50 && green < 150 && blue < 100) {
                    totalBrown++;
                }

                // Count yellow pixels (disease indicator)
                if (red > 150 && green > 150 && blue < 100) {
                    totalYellow++;
                }

                // Count red/orange pixels (rust indicator)
                if (red > 150 && green < 100 && blue < 100) {
                    totalRed++;
                }
            }
        }

        // Calculate percentages
        features.put("greenPercent", (totalGreen * 100.0) / totalPixels);
        features.put("brownPercent", (totalBrown * 100.0) / totalPixels);
        features.put("yellowPercent", (totalYellow * 100.0) / totalPixels);
        features.put("redPercent", (totalRed * 100.0) / totalPixels);

        return features;
    }

    /**
     * Detect disease based on image features
     */
    private Disease detectDisease(Map<String, Double> features) {
        double brownPercent = features.get("brownPercent");
        double yellowPercent = features.get("yellowPercent");
        double redPercent = features.get("redPercent");
        double greenPercent = features.get("greenPercent");

        String diseaseName;

        // Rule-based classification
        if (brownPercent > 20) {
            diseaseName = "Bacterial Blight";
        } else if (redPercent > 15) {
            diseaseName = "Leaf Rust";
        } else if (yellowPercent > 25) {
            diseaseName = "Early Blight";
        } else if (brownPercent > 10 && yellowPercent > 10) {
            diseaseName = "Late Blight";
        } else if (greenPercent > 70) {
            diseaseName = "Healthy Leaf";
        } else {
            diseaseName = "Leaf Spot";
        }

        // Find disease in database
        Disease disease = diseaseRepository.findByName(diseaseName);

        // If not found, return a default
        if (disease == null) {
            disease = new Disease();
            disease.setName(diseaseName);
            disease.setSymptoms("Unable to determine specific symptoms");
            disease.setTreatment("Please consult an agriculture expert");
        }

        return disease;
    }

    /**
     * Calculate confidence score
     */
    private double calculateConfidence(Map<String, Double> features) {
        double maxFeature = Collections.max(features.values());
        // Normalize to 0-100 range with some variation
        double confidence = Math.min(90, 50 + maxFeature);
        return Math.round(confidence * 100.0) / 100.0;
    }

    /**
     * Get analysis history
     */
    public List<AnalysisRecord> getAnalysisHistory() {
        return analysisRepository.findAllByOrderByAnalysisDateDesc();
    }

    /**
     * Get recent analyses
     */
    public List<AnalysisRecord> getRecentAnalyses() {
        return analysisRepository.findTop10ByOrderByAnalysisDateDesc();
    }

    /**
     * Get statistics
     */
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalDiseases", diseaseRepository.count());
        stats.put("totalAnalyses", analysisRepository.count());
        stats.put("cropTypes", diseaseRepository.findAllCropTypes());
        return stats;
    }
}
