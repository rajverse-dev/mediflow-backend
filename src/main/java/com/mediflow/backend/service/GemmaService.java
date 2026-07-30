package com.mediflow.backend.service;

import com.mediflow.backend.model.DailyReport;
import com.mediflow.backend.model.AIAnalysis;
import com.mediflow.backend.model.ShelfImage;
import com.mediflow.backend.dto.DailyReportRequestDto;

public interface GemmaService {
    AIAnalysis analyzeReport(DailyReport report);
    DailyReportRequestDto extractReportFromVoice(String transcript, String languageCode);
    ShelfImage analyzeShelfImage(byte[] imageBytes, String fileName, String contentType);
}
