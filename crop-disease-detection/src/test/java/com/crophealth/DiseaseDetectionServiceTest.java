package com.crophealth;

import com.crophealth.model.Disease;
import com.crophealth.repository.DiseaseRepository;
import com.crophealth.service.DiseaseDetectionService;
import com.crophealth.service.ImageProcessingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Disease Detection Service.
 * 
 * @author Bindushree G
 */
@SpringBootTest
@ActiveProfiles("test")
class DiseaseDetectionServiceTest {

    @Autowired
    private DiseaseDetectionService diseaseDetectionService;

    @Autowired
    private DiseaseRepository diseaseRepository;

    @Autowired
    private ImageProcessingService imageProcessingService;

    @BeforeEach
    void setUp() {
        // Setup test data if needed
    }

    @Test
    void contextLoads() {
        assertNotNull(diseaseDetectionService);
        assertNotNull(imageProcessingService);
    }

    @Test
    void testGetAllDiseases() {
        List<Disease> diseases = diseaseDetectionService.getAllDiseases();
        assertNotNull(diseases);
    }

    @Test
    void testDiseaseRepository() {
        // Test repository operations
        Disease testDisease = new Disease();
        testDisease.setName("Test Disease");
        testDisease.setCropType("Test Crop");
        testDisease.setSymptoms("Test symptoms");
        testDisease.setTreatment("Test treatment");
        
        Disease saved = diseaseRepository.save(testDisease);
        assertNotNull(saved.getId());
        
        Disease found = diseaseRepository.findById(saved.getId()).orElse(null);
        assertNotNull(found);
        assertEquals("Test Disease", found.getName());
        
        // Cleanup
        diseaseRepository.delete(saved);
    }

    @Test
    void testFindByCropType() {
        // Add test disease
        Disease testDisease = new Disease();
        testDisease.setName("Tomato Test Disease");
        testDisease.setCropType("Tomato");
        testDisease.setSymptoms("Test symptoms");
        testDisease.setTreatment("Test treatment");
        diseaseRepository.save(testDisease);
        
        List<Disease> tomatoDiseases = diseaseRepository.findByCropTypeIgnoreCase("tomato");
        assertFalse(tomatoDiseases.isEmpty());
        
        // Cleanup
        diseaseRepository.delete(testDisease);
    }
}
