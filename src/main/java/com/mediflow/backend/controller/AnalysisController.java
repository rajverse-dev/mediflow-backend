package com.mediflow.backend.controller;

import com.mediflow.backend.model.AnalysisRequest;
import com.mediflow.backend.model.AnalysisResponse;
import com.mediflow.backend.service.AnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/analysis")
public class AnalysisController {

    private final AnalysisService analysisService;

    @Autowired
    public AnalysisController(AnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    @PostMapping
    public ResponseEntity<AnalysisResponse> getAnalysis(@RequestBody AnalysisRequest request) {
        AnalysisResponse response = analysisService.performAnalysis(request);
        return ResponseEntity.ok(response);
    }
}
