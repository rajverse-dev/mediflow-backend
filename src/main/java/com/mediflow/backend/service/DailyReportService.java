package com.mediflow.backend.service;

import com.mediflow.backend.dto.DailyReportRequestDto;
import com.mediflow.backend.dto.DailyReportResponseDto;
import java.util.List;

public interface DailyReportService {
    DailyReportResponseDto saveReport(DailyReportRequestDto dto);
    DailyReportResponseDto getReportById(Long id);
    List<DailyReportResponseDto> getAllReports();
    DailyReportResponseDto updateReport(Long id, DailyReportRequestDto dto);
    void deleteReport(Long id);
}
