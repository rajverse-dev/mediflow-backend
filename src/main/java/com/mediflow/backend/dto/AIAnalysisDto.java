package com.mediflow.backend.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AIAnalysisDto {
    private Long id;
    private String riskLevel;
    private String stockPrediction;
    private String demandForecast;
    private String recommendation;
    private String summary;
    private LocalDateTime generatedAt;
}
