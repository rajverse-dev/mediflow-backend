package com.mediflow.backend.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoiceExtractRequest {
    private String transcript;
    private String languageCode;
}
