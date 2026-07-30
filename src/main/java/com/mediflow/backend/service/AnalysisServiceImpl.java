package com.mediflow.backend.service;

import com.mediflow.backend.model.AnalysisRequest;
import com.mediflow.backend.model.AnalysisResponse;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class AnalysisServiceImpl implements AnalysisService {

    @Override
    public AnalysisResponse performAnalysis(AnalysisRequest request) {
        String summary = String.format(
            "Analysis complete for %s. Today, you recorded %d patients with %d doctors present. Stock analysis indicates standard consumption levels.",
            request.getPhcName(), request.getPatientsToday(), request.getDoctorsPresent()
        );

        return new AnalysisResponse(
            request.getPhcName(),
            "SUCCESS",
            summary,
            Arrays.asList(
                "Increase paracetamol orders based on current consumption",
                "Ensure sufficient hydration packs (ORS) are available due to warm weather"
            ),
            Arrays.asList(
                "Beds availability is low (currently " + request.getBedsAvailable() + " beds)"
            )
        );
    }
}
