package com.crophealth.model;

import jakarta.persistence.*;

/**
 * Disease Entity - Represents a crop disease in the database
 * 
 * @author Bindushree G
 */
@Entity
@Table(name = "diseases")
public class Disease {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "crop_type")
    private String cropType;

    @Column(columnDefinition = "TEXT")
    private String symptoms;

    @Column(columnDefinition = "TEXT")
    private String treatment;

    @Column(columnDefinition = "TEXT")
    private String prevention;

    // Default Constructor
    public Disease() {
    }

    // Parameterized Constructor
    public Disease(String name, String cropType, String symptoms, String treatment, String prevention) {
        this.name = name;
        this.cropType = cropType;
        this.symptoms = symptoms;
        this.treatment = treatment;
        this.prevention = prevention;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCropType() {
        return cropType;
    }

    public void setCropType(String cropType) {
        this.cropType = cropType;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public String getTreatment() {
        return treatment;
    }

    public void setTreatment(String treatment) {
        this.treatment = treatment;
    }

    public String getPrevention() {
        return prevention;
    }

    public void setPrevention(String prevention) {
        this.prevention = prevention;
    }

    @Override
    public String toString() {
        return "Disease [id=" + id + ", name=" + name + ", cropType=" + cropType + "]";
    }
}
