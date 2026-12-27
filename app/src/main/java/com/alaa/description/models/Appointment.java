package com.alaa.description.models;

import java.io.Serializable;

public class Appointment implements Serializable {
    private String id;
    private String doctorId;
    private String doctorName;
    private String doctorSpecialty;
    private String clinicAddress;
    private String patientId;
    private String patientName;
    private String date;
    private String time;
    private String visitReason;
    private String status; // Pending, Confirmed, Completed, Cancelled
    private String doctorNotes;
    private double consultationFee;
    private boolean isRated;

    public Appointment() {
    }

    public Appointment(String id, String doctorId, String doctorName, String doctorSpecialty,
                       String clinicAddress, String patientId, String patientName,
                       String date, String time, String visitReason, String status,
                       String doctorNotes, double consultationFee, boolean isRated) {
        this.id = id;
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.doctorSpecialty = doctorSpecialty;
        this.clinicAddress = clinicAddress;
        this.patientId = patientId;
        this.patientName = patientName;
        this.date = date;
        this.time = time;
        this.visitReason = visitReason;
        this.status = status;
        this.doctorNotes = doctorNotes;
        this.consultationFee = consultationFee;
        this.isRated = isRated;
    }

    // Getters & Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public String getDoctorSpecialty() { return doctorSpecialty; }
    public void setDoctorSpecialty(String doctorSpecialty) { this.doctorSpecialty = doctorSpecialty; }

    public String getClinicAddress() { return clinicAddress; }
    public void setClinicAddress(String clinicAddress) { this.clinicAddress = clinicAddress; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getVisitReason() { return visitReason; }
    public void setVisitReason(String visitReason) { this.visitReason = visitReason; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDoctorNotes() { return doctorNotes; }
    public void setDoctorNotes(String doctorNotes) { this.doctorNotes = doctorNotes; }

    public double getConsultationFee() { return consultationFee; }
    public void setConsultationFee(double consultationFee) { this.consultationFee = consultationFee; }

    public boolean isRated() { return isRated; }
    public void setRated(boolean rated) { isRated = rated; }
}