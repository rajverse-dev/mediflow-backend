package com.mediflow.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "daily_reports")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DailyReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "health_center_id", nullable = false)
    @NotNull(message = "Health Center is required")
    private HealthCenter healthCenter;

    @NotNull(message = "Report date is required")
    @Column(name = "report_date", nullable = false)
    private LocalDate reportDate;

    @Min(value = 0, message = "Patients count cannot be negative")
    @Column(name = "patients_today", nullable = false)
    private int patientsToday;

    @Min(value = 0, message = "Doctors present cannot be negative")
    @Column(name = "doctors_present", nullable = false)
    private int doctorsPresent;

    @Min(value = 0, message = "Beds available cannot be negative")
    @Column(name = "beds_available", nullable = false)
    private int bedsAvailable;

    @Min(value = 0, message = "Paracetamol stock cannot be negative")
    @Column(name = "paracetamol_stock", nullable = false)
    private int paracetamolStock;

    @Min(value = 0, message = "ORS stock cannot be negative")
    @Column(name = "ors_stock", nullable = false)
    private int orsStock;

    @Min(value = 0, message = "Insulin stock cannot be negative")
    @Column(name = "insulin_stock", nullable = false)
    private int insulinStock;

    @Column(columnDefinition = "TEXT")
    private String remarks;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToOne(mappedBy = "dailyReport", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private AIAnalysis aiAnalysis;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
