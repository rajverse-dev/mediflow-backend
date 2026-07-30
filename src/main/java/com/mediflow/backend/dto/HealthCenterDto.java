package com.mediflow.backend.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HealthCenterDto {
    private Long id;
    private String name;
    private String district;
    private String location;
}
