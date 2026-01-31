package com.crophealth.repository;

import com.crophealth.model.AnalysisRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Analysis Repository - Database operations for AnalysisRecord entity
 * 
 * @author Bindushree G
 */
@Repository
public interface AnalysisRepository extends JpaRepository<AnalysisRecord, Long> {

    // Find all records ordered by date (newest first)
    List<AnalysisRecord> findAllByOrderByAnalysisDateDesc();

    // Find records by detected disease
    List<AnalysisRecord> findByDetectedDisease(String diseaseName);

    // Get recent analysis records (top 10)
    List<AnalysisRecord> findTop10ByOrderByAnalysisDateDesc();

    // Count total analyses
    @Query("SELECT COUNT(a) FROM AnalysisRecord a")
    Long countTotalAnalyses();

    // Get most detected disease
    @Query("SELECT a.detectedDisease, COUNT(a) as cnt FROM AnalysisRecord a " +
           "GROUP BY a.detectedDisease ORDER BY cnt DESC")
    List<Object[]> getMostDetectedDiseases();
}
