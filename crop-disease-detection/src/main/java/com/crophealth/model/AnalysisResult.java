package com.crophealth.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * Model class representing the result of a disease analysis.
 * This is not a JPA entity but a data transfer object for analysis results.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalysisResult {

    private Long analysisId;
    private String diseaseName;
    private String cropType;
    private Double confidence;
    private AnalysisHistory.Severity severity;
    private List<String> symptoms;
    private String treatment;
    private List<String> preventionTips;
    private ImageFeatures extractedFeatures;
    private Long processingTimeMs;
    private boolean healthy;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ImageFeatures {
        private double[] colorHistogram;
        private double averageHue;
        private double averageSaturation;
        private double averageBrightness;
        private double textureContrast;
        private double textureEnergy;
        private int affectedAreaPercentage;
    }

    /**
     * Creates a result indicating a healthy leaf with no disease detected.
     */
    public static AnalysisResult healthy(String cropType, ImageFeatures features, long processingTime) {
        return AnalysisResult.builder()
                .diseaseName("Healthy")
                .cropType(cropType)
                .confidence(95.0)
                .severity(AnalysisHistory.Severity.NONE)
                .symptoms(List.of("No disease symptoms detected"))
                .treatment("No treatment required. Continue regular care.")
                .preventionTips(List.of(
                        "Maintain proper watering schedule",
                        "Ensure adequate sunlight",
                        "Monitor regularly for early detection"
                ))
                .extractedFeatures(features)
                .processingTimeMs(processingTime)
                .healthy(true)
                .build();
    }
}
