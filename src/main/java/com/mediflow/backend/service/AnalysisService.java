package com.mediflow.backend.service;

import com.mediflow.backend.model.AnalysisRequest;
import com.mediflow.backend.model.AnalysisResponse;

public interface AnalysisService {
    AnalysisResponse performAnalysis(AnalysisRequest request);
}
