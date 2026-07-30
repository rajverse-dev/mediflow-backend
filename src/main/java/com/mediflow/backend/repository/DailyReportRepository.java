package com.mediflow.backend.repository;

import com.mediflow.backend.model.DailyReport;
import com.mediflow.backend.model.HealthCenter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface DailyReportRepository extends JpaRepository<DailyReport, Long> {
    
    // Find reports by health center
    List<DailyReport> findByHealthCenter(HealthCenter healthCenter);
    
    // Find reports by health center ID
    List<DailyReport> findByHealthCenterId(Long healthCenterId);

    // Find reports by date
    List<DailyReport> findByReportDate(LocalDate reportDate);

    // Find latest report for a specific health center
    Optional<DailyReport> findFirstByHealthCenterOrderByReportDateDesc(HealthCenter healthCenter);

    // Find latest report globally
    Optional<DailyReport> findFirstByOrderByReportDateDesc();
}
