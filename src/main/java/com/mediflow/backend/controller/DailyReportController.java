package com.mediflow.backend.controller;

import com.mediflow.backend.dto.DailyReportRequestDto;
import com.mediflow.backend.dto.DailyReportResponseDto;
import com.mediflow.backend.dto.VoiceExtractRequest;
import com.mediflow.backend.service.DailyReportService;
import com.mediflow.backend.service.GemmaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reports")
public class DailyReportController {

    private final DailyReportService dailyReportService;
    private final GemmaService gemmaService;

    @Autowired
    public DailyReportController(DailyReportService dailyReportService, GemmaService gemmaService) {
        this.dailyReportService = dailyReportService;
        this.gemmaService = gemmaService;
    }

    @PostMapping
    public ResponseEntity<DailyReportResponseDto> createReport(@Valid @RequestBody DailyReportRequestDto dto) {
        DailyReportResponseDto saved = dailyReportService.saveReport(dto);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DailyReportResponseDto>> getAllReports() {
        List<DailyReportResponseDto> list = dailyReportService.getAllReports();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DailyReportResponseDto> getReportById(@PathVariable Long id) {
        DailyReportResponseDto report = dailyReportService.getReportById(id);
        return ResponseEntity.ok(report);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DailyReportResponseDto> updateReport(
            @PathVariable Long id, 
            @Valid @RequestBody DailyReportRequestDto dto) {
        DailyReportResponseDto updated = dailyReportService.updateReport(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
        dailyReportService.deleteReport(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/voice-extract")
    public ResponseEntity<DailyReportRequestDto> extractReport(@RequestBody VoiceExtractRequest request) {
        DailyReportRequestDto dto = gemmaService.extractReportFromVoice(request.getTranscript(), request.getLanguageCode());
        return ResponseEntity.ok(dto);
    }
}
