package com.crophealth.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * AnalysisRecord Entity - Stores history of image analysis
 * 
 * @author Bindushree G
 */
@Entity
@Table(name = "analysis_records")
public class AnalysisRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "image_name")
    private String imageName;

    @Column(name = "detected_disease")
    private String detectedDisease;

    @Column(name = "confidence_score")
    private Double confidenceScore;

    @Column(name = "analysis_date")
    private LocalDateTime analysisDate;

    // Default Constructor
    public AnalysisRecord() {
        this.analysisDate = LocalDateTime.now();
    }

    // Parameterized Constructor
    public AnalysisRecord(String imageName, String detectedDisease, Double confidenceScore) {
        this.imageName = imageName;
        this.detectedDisease = detectedDisease;
        this.confidenceScore = confidenceScore;
        this.analysisDate = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public String getDetectedDisease() {
        return detectedDisease;
    }

    public void setDetectedDisease(String detectedDisease) {
        this.detectedDisease = detectedDisease;
    }

    public Double getConfidenceScore() {
        return confidenceScore;
    }

    public void setConfidenceScore(Double confidenceScore) {
        this.confidenceScore = confidenceScore;
    }

    public LocalDateTime getAnalysisDate() {
        return analysisDate;
    }

    public void setAnalysisDate(LocalDateTime analysisDate) {
        this.analysisDate = analysisDate;
    }

    @Override
    public String toString() {
        return "AnalysisRecord [id=" + id + ", disease=" + detectedDisease + ", score=" + confidenceScore + "]";
    }
}
