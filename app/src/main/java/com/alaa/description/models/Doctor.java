package com.alaa.description.models;

import java.io.Serializable;
import java.util.List;

public class Doctor implements Serializable {
    private String id;
    private String name;
    private String specialty;
    private String bio;
    private String clinicAddress;
    private String workingHours;
    private double rating;
    private int experienceYears;
    private double consultationFee;
    private String imageUrl;
    private List<String> availableSlots;

    // Constructor فارغ مطلوب لـ Firebase Firestore
    public Doctor() {
    }

    public Doctor(String id, String name, String specialty, String bio, String clinicAddress,
                  String workingHours, double rating, int experienceYears, double consultationFee,
                  String imageUrl, List<String> availableSlots) {
        this.id = id;
        this.name = name;
        this.specialty = specialty;
        this.bio = bio;
        this.clinicAddress = clinicAddress;
        this.workingHours = workingHours;
        this.rating = rating;
        this.experienceYears = experienceYears;
        this.consultationFee = consultationFee;
        this.imageUrl = imageUrl;
        this.availableSlots = availableSlots;
    }

    // Getters & Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getClinicAddress() { return clinicAddress; }
    public void setClinicAddress(String clinicAddress) { this.clinicAddress = clinicAddress; }

    public String getWorkingHours() { return workingHours; }
    public void setWorkingHours(String workingHours) { this.workingHours = workingHours; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }

    public double getConsultationFee() { return consultationFee; }
    public void setConsultationFee(double consultationFee) { this.consultationFee = consultationFee; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public List<String> getAvailableSlots() { return availableSlots; }
    public void setAvailableSlots(List<String> availableSlots) { this.availableSlots = availableSlots; }
}