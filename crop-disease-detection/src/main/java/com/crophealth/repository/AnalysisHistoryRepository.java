package com.crophealth.repository;

import com.crophealth.model.AnalysisHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for AnalysisHistory entity operations.
 * Provides methods to track and retrieve disease analysis history.
 */
@Repository
public interface AnalysisHistoryRepository extends JpaRepository<AnalysisHistory, Long> {

    /**
     * Find all analyses for a specific crop type.
     */
    List<AnalysisHistory> findByCropTypeIgnoreCase(String cropType);

    /**
     * Find analyses within a date range.
     */
    List<AnalysisHistory> findByAnalyzedAtBetween(LocalDateTime start, LocalDateTime end);

    /**
     * Find analyses by severity level.
     */
    List<AnalysisHistory> findBySeverity(AnalysisHistory.Severity severity);

    /**
     * Get recent analyses with pagination.
     */
    Page<AnalysisHistory> findAllByOrderByAnalyzedAtDesc(Pageable pageable);

    /**
     * Find analyses by detected disease ID.
     */
    List<AnalysisHistory> findByDetectedDiseaseId(Long diseaseId);

    /**
     * Count analyses by disease for statistics.
     */
    @Query("SELECT ah.detectedDisease.name, COUNT(ah) FROM AnalysisHistory ah " +
           "WHERE ah.detectedDisease IS NOT NULL " +
           "GROUP BY ah.detectedDisease.name ORDER BY COUNT(ah) DESC")
    List<Object[]> countByDisease();

    /**
     * Get average confidence by crop type.
     */
    @Query("SELECT ah.cropType, AVG(ah.confidence) FROM AnalysisHistory ah " +
           "GROUP BY ah.cropType")
    List<Object[]> averageConfidenceByCropType();

    /**
     * Find high severity cases for alerts.
     */
    @Query("SELECT ah FROM AnalysisHistory ah WHERE ah.severity IN :severities " +
           "AND ah.analyzedAt >= :since ORDER BY ah.analyzedAt DESC")
    List<AnalysisHistory> findHighSeverityCases(
            @Param("severities") List<AnalysisHistory.Severity> severities,
            @Param("since") LocalDateTime since
    );
}
