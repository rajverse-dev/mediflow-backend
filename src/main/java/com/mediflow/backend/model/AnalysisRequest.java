package com.mediflow.backend.model;

public class AnalysisRequest {
    private String phcName;
    private int paracetamol;
    private int ors;
    private int insulin;
    private int bedsAvailable;
    private int doctorsPresent;
    private int patientsToday;
    private String notes;

    // Getters and Setters
    public String getPhcName() { return phcName; }
    public void setPhcName(String phcName) { this.phcName = phcName; }

    public int getParacetamol() { return paracetamol; }
    public void setParacetamol(int paracetamol) { this.paracetamol = paracetamol; }

    public int getOrs() { return ors; }
    public void setOrs(int ors) { this.ors = ors; }

    public int getInsulin() { return insulin; }
    public void setInsulin(int insulin) { this.insulin = insulin; }

    public int getBedsAvailable() { return bedsAvailable; }
    public void setBedsAvailable(int bedsAvailable) { this.bedsAvailable = bedsAvailable; }

    public int getDoctorsPresent() { return doctorsPresent; }
    public void setDoctorsPresent(int doctorsPresent) { this.doctorsPresent = doctorsPresent; }

    public int getPatientsToday() { return patientsToday; }
    public void setPatientsToday(int patientsToday) { this.patientsToday = patientsToday; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
