package com.mediflow.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DailyReportRequestDto {
    @NotBlank(message = "PHC Name is required")
    private String phcName;

    private String district;
    private String location;

    private LocalDate reportDate;

    @Min(value = 0, message = "Patients today cannot be negative")
    private int patientsToday;

    @Min(value = 0, message = "Doctors present cannot be negative")
    private int doctorsPresent;

    @Min(value = 0, message = "Beds available cannot be negative")
    private int bedsAvailable;

    @Min(value = 0, message = "Paracetamol stock cannot be negative")
    private int paracetamolStock;

    @Min(value = 0, message = "ORS stock cannot be negative")
    private int orsStock;

    @Min(value = 0, message = "Insulin stock cannot be negative")
    private int insulinStock;

    private String remarks;
}
