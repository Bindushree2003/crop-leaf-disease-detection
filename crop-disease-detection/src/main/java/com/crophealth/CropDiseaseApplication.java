package com.crophealth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Application Class for Crop Disease Detection System
 * 
 * @author Bindushree G
 */
@SpringBootApplication
public class CropDiseaseApplication {

    public static void main(String[] args) {
        SpringApplication.run(CropDiseaseApplication.class, args);
        System.out.println("=================================");
        System.out.println("Crop Disease Detection System Started!");
        System.out.println("Visit: http://localhost:8080");
        System.out.println("=================================");
    }
}
