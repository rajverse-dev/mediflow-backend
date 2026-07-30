package com.mediflow.backend.model;

import java.util.List;

public class AnalysisResponse {
    private String phcName;
    private String status;
    private String aiSummary;
    private List<String> recommendations;
    private List<String> warnings;

    // Constructors
    public AnalysisResponse() {}

    public AnalysisResponse(String phcName, String status, String aiSummary, List<String> recommendations, List<String> warnings) {
        this.phcName = phcName;
        this.status = status;
        this.aiSummary = aiSummary;
        this.recommendations = recommendations;
        this.warnings = warnings;
    }

    // Getters and Setters
    public String getPhcName() { return phcName; }
    public void setPhcName(String phcName) { this.phcName = phcName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getAiSummary() { return aiSummary; }
    public void setAiSummary(String aiSummary) { this.aiSummary = aiSummary; }

    public List<String> getRecommendations() { return recommendations; }
    public void setRecommendations(List<String> recommendations) { this.recommendations = recommendations; }

    public List<String> getWarnings() { return warnings; }
    public void setWarnings(List<String> warnings) { this.warnings = warnings; }
}
