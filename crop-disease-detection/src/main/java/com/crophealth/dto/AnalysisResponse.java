package com.crophealth.dto;

import com.crophealth.model.AnalysisHistory;
import com.crophealth.model.AnalysisResult;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Data Transfer Object for API responses containing analysis results.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalysisResponse {

    private Long id;
    private String diseaseName;
    private String cropType;
    private Double confidence;
    private String severity;
    private List<String> symptoms;
    private String treatment;
    private List<String> preventionTips;
    private boolean healthy;
    private Long processingTimeMs;
    private LocalDateTime analyzedAt;
    private String message;

    /**
     * Creates an AnalysisResponse from an AnalysisResult.
     */
    public static AnalysisResponse fromResult(AnalysisResult result, Long analysisId) {
        return AnalysisResponse.builder()
                .id(analysisId)
                .diseaseName(result.getDiseaseName())
                .cropType(result.getCropType())
                .confidence(Math.round(result.getConfidence() * 10.0) / 10.0)
                .severity(result.getSeverity().name())
                .symptoms(result.getSymptoms())
                .treatment(result.getTreatment())
                .preventionTips(result.getPreventionTips())
                .healthy(result.isHealthy())
                .processingTimeMs(result.getProcessingTimeMs())
                .analyzedAt(LocalDateTime.now())
                .message(result.isHealthy() 
                        ? "Good news! Your crop appears healthy." 
                        : "Disease detected. Please review treatment recommendations.")
                .build();
    }
}
