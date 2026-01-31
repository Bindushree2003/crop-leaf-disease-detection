package com.crophealth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for Crop Disease Detection System.
 * This Spring Boot application provides REST APIs for analyzing
 * crop leaf images and detecting diseases.
 * 
 * @author Bindushree G
 */
@SpringBootApplication
public class CropDiseaseDetectionApplication {

    public static void main(String[] args) {
        SpringApplication.run(CropDiseaseDetectionApplication.class, args);
        System.out.println("===========================================");
        System.out.println("Crop Disease Detection System Started!");
        System.out.println("API available at: http://localhost:8080/api");
        System.out.println("===========================================");
    }
}
