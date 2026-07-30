package com.mediflow.backend.dto;

import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DailyReportResponseDto {
    private Long id;
    private HealthCenterDto healthCenter;
    private LocalDate reportDate;
    private int patientsToday;
    private int doctorsPresent;
    private int bedsAvailable;
    private int paracetamolStock;
    private int orsStock;
    private int insulinStock;
    private String remarks;
    private LocalDateTime createdAt;
    private AIAnalysisDto aiAnalysis;
}
