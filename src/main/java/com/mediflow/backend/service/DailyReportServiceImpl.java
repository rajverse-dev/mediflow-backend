package com.mediflow.backend.service;

import com.mediflow.backend.dto.DailyReportRequestDto;
import com.mediflow.backend.dto.DailyReportResponseDto;
import com.mediflow.backend.dto.HealthCenterDto;
import com.mediflow.backend.dto.AIAnalysisDto;
import com.mediflow.backend.exception.ResourceNotFoundException;
import com.mediflow.backend.model.DailyReport;
import com.mediflow.backend.model.HealthCenter;
import com.mediflow.backend.model.AIAnalysis;
import com.mediflow.backend.repository.DailyReportRepository;
import com.mediflow.backend.repository.HealthCenterRepository;
import com.mediflow.backend.repository.AIAnalysisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DailyReportServiceImpl implements DailyReportService {

    private final DailyReportRepository dailyReportRepository;
    private final HealthCenterRepository healthCenterRepository;
    private final AIAnalysisRepository aiAnalysisRepository;
    private final GemmaService gemmaService;

    @Autowired
    public DailyReportServiceImpl(
            DailyReportRepository dailyReportRepository, 
            HealthCenterRepository healthCenterRepository,
            AIAnalysisRepository aiAnalysisRepository,
            GemmaService gemmaService) {
        this.dailyReportRepository = dailyReportRepository;
        this.healthCenterRepository = healthCenterRepository;
        this.aiAnalysisRepository = aiAnalysisRepository;
        this.gemmaService = gemmaService;
    }

    @Override
    @Transactional
    public DailyReportResponseDto saveReport(DailyReportRequestDto dto) {
        HealthCenter healthCenter = healthCenterRepository.findByName(dto.getPhcName())
                .orElseGet(() -> {
                    HealthCenter newCenter = HealthCenter.builder()
                            .name(dto.getPhcName())
                            .district(dto.getDistrict() != null ? dto.getDistrict() : "Unknown")
                            .location(dto.getLocation() != null ? dto.getLocation() : "Unknown")
                            .build();
                    return healthCenterRepository.save(newCenter);
                });

        LocalDate date = dto.getReportDate() != null ? dto.getReportDate() : LocalDate.now();

        DailyReport dailyReport = DailyReport.builder()
                .healthCenter(healthCenter)
                .reportDate(date)
                .patientsToday(dto.getPatientsToday())
                .doctorsPresent(dto.getDoctorsPresent())
                .bedsAvailable(dto.getBedsAvailable())
                .paracetamolStock(dto.getParacetamolStock())
                .orsStock(dto.getOrsStock())
                .insulinStock(dto.getInsulinStock())
                .remarks(dto.getRemarks())
                .build();

        DailyReport saved = dailyReportRepository.save(dailyReport);

        // Run Gemma analysis
        AIAnalysis aiAnalysis = gemmaService.analyzeReport(saved);
        aiAnalysis.setDailyReport(saved);
        AIAnalysis savedAi = aiAnalysisRepository.save(aiAnalysis);
        
        saved.setAiAnalysis(savedAi);

        return mapToDto(saved);
    }

    @Override
    public DailyReportResponseDto getReportById(Long id) {
        DailyReport report = dailyReportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DailyReport not found with id: " + id));
        return mapToDto(report);
    }

    @Override
    public List<DailyReportResponseDto> getAllReports() {
        return dailyReportRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public DailyReportResponseDto updateReport(Long id, DailyReportRequestDto dto) {
        DailyReport report = dailyReportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DailyReport not found with id: " + id));

        HealthCenter healthCenter = healthCenterRepository.findByName(dto.getPhcName())
                .orElseThrow(() -> new ResourceNotFoundException("HealthCenter not found with name: " + dto.getPhcName()));

        LocalDate date = dto.getReportDate() != null ? dto.getReportDate() : report.getReportDate();

        report.setHealthCenter(healthCenter);
        report.setReportDate(date);
        report.setPatientsToday(dto.getPatientsToday());
        report.setDoctorsPresent(dto.getDoctorsPresent());
        report.setBedsAvailable(dto.getBedsAvailable());
        report.setParacetamolStock(report.getParacetamolStock());
        report.setOrsStock(dto.getOrsStock());
        report.setInsulinStock(dto.getInsulinStock());
        report.setRemarks(dto.getRemarks());

        // Refresh/re-run AI Analysis on update
        if (report.getAiAnalysis() != null) {
            aiAnalysisRepository.delete(report.getAiAnalysis());
        }
        AIAnalysis aiAnalysis = gemmaService.analyzeReport(report);
        aiAnalysis.setDailyReport(report);
        AIAnalysis savedAi = aiAnalysisRepository.save(aiAnalysis);
        report.setAiAnalysis(savedAi);

        DailyReport updated = dailyReportRepository.save(report);
        return mapToDto(updated);
    }

    @Override
    @Transactional
    public void deleteReport(Long id) {
        DailyReport report = dailyReportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DailyReport not found with id: " + id));
        dailyReportRepository.delete(report);
    }

    private DailyReportResponseDto mapToDto(DailyReport report) {
        HealthCenterDto hcDto = HealthCenterDto.builder()
                .id(report.getHealthCenter().getId())
                .name(report.getHealthCenter().getName())
                .district(report.getHealthCenter().getDistrict())
                .location(report.getHealthCenter().getLocation())
                .build();

        AIAnalysisDto aiDto = null;
        if (report.getAiAnalysis() != null) {
            aiDto = AIAnalysisDto.builder()
                    .id(report.getAiAnalysis().getId())
                    .riskLevel(report.getAiAnalysis().getRiskLevel())
                    .stockPrediction(report.getAiAnalysis().getStockPrediction())
                    .demandForecast(report.getAiAnalysis().getDemandForecast())
                    .recommendation(report.getAiAnalysis().getRecommendation())
                    .summary(report.getAiAnalysis().getSummary())
                    .generatedAt(report.getAiAnalysis().getGeneratedAt())
                    .build();
        }

        return DailyReportResponseDto.builder()
                .id(report.getId())
                .healthCenter(hcDto)
                .reportDate(report.getReportDate())
                .patientsToday(report.getPatientsToday())
                .doctorsPresent(report.getDoctorsPresent())
                .bedsAvailable(report.getBedsAvailable())
                .paracetamolStock(report.getParacetamolStock())
                .orsStock(report.getOrsStock())
                .insulinStock(report.getInsulinStock())
                .remarks(report.getRemarks())
                .createdAt(report.getCreatedAt())
                .aiAnalysis(aiDto)
                .build();
    }
}
