package com.mediflow.backend.service;

import com.mediflow.backend.dto.HealthCenterDto;
import java.util.List;

public interface HealthCenterService {
    HealthCenterDto saveHealthCenter(HealthCenterDto dto);
    HealthCenterDto getHealthCenterById(Long id);
    List<HealthCenterDto> getAllHealthCenters();
    HealthCenterDto updateHealthCenter(Long id, HealthCenterDto dto);
    void deleteHealthCenter(Long id);
}
