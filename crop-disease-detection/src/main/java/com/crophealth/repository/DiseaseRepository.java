package com.crophealth.repository;

import com.crophealth.model.Disease;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Disease Repository - Database operations for Disease entity
 * 
 * @author Bindushree G
 */
@Repository
public interface DiseaseRepository extends JpaRepository<Disease, Long> {

    // Find disease by name
    Disease findByName(String name);

    // Find diseases by crop type
    List<Disease> findByCropType(String cropType);

    // Search diseases by name containing keyword
    List<Disease> findByNameContainingIgnoreCase(String keyword);

    // Get all unique crop types
    @Query("SELECT DISTINCT d.cropType FROM Disease d")
    List<String> findAllCropTypes();

    // Count diseases by crop type
    Long countByCropType(String cropType);
}
