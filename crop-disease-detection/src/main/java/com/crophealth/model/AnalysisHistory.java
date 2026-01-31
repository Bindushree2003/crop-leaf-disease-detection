package com.crophealth.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * Entity class representing analysis history records.
 * Stores information about each disease detection analysis performed.
 */
@Entity
@Table(name = "analysis_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnalysisHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "image_path")
    private String imagePath;

    @Column(name = "original_filename")
    private String originalFilename;

    @Column(name = "crop_type", length = 50)
    private String cropType;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "disease_id")
    private Disease detectedDisease;

    @Column(nullable = false)
    private Double confidence;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Severity severity;

    @Column(name = "analyzed_at", nullable = false)
    private LocalDateTime analyzedAt;

    @Column(name = "processing_time_ms")
    private Long processingTimeMs;

    @Column(columnDefinition = "TEXT")
    private String notes;

    public enum Severity {
        NONE,
        LOW,
        MODERATE,
        HIGH,
        SEVERE
    }

    @PrePersist
    protected void onCreate() {
        analyzedAt = LocalDateTime.now();
    }
}
