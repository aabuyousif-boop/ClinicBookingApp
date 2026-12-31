
package com.alaa.description.doctor;

public class Appointment {

    public String id;
    public String patientName;
    public String status;
    public String date;
    public String time;
    public String visitReason;

    public Appointment() {
        // Required empty constructor
    }

    public Appointment(String id, String patientName,
                       String status, String date,
                       String time, String visitReason) {
        this.id = id;
        this.patientName = patientName;
        this.status = status;
        this.date = date;
        this.time = time;
        this.visitReason = visitReason;

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getVisitReason() {
        return visitReason;
    }

    public void setVisitReason(String visitReason) {
        this.visitReason = visitReason;
    }
}

