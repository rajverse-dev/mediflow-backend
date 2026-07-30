package com.mediflow.backend.service;

import com.mediflow.backend.dto.HealthCenterDto;
import com.mediflow.backend.exception.ResourceNotFoundException;
import com.mediflow.backend.model.HealthCenter;
import com.mediflow.backend.repository.HealthCenterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HealthCenterServiceImpl implements HealthCenterService {

    private final HealthCenterRepository healthCenterRepository;

    @Autowired
    public HealthCenterServiceImpl(HealthCenterRepository healthCenterRepository) {
        this.healthCenterRepository = healthCenterRepository;
    }

    @Override
    public HealthCenterDto saveHealthCenter(HealthCenterDto dto) {
        HealthCenter healthCenter = HealthCenter.builder()
                .name(dto.getName())
                .district(dto.getDistrict())
                .location(dto.getLocation())
                .build();
        HealthCenter saved = healthCenterRepository.save(healthCenter);
        return mapToDto(saved);
    }

    @Override
    public HealthCenterDto getHealthCenterById(Long id) {
        HealthCenter healthCenter = healthCenterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("HealthCenter not found with id: " + id));
        return mapToDto(healthCenter);
    }

    @Override
    public List<HealthCenterDto> getAllHealthCenters() {
        return healthCenterRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public HealthCenterDto updateHealthCenter(Long id, HealthCenterDto dto) {
        HealthCenter healthCenter = healthCenterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("HealthCenter not found with id: " + id));
        
        healthCenter.setName(dto.getName());
        healthCenter.setDistrict(dto.getDistrict());
        healthCenter.setLocation(dto.getLocation());
        
        HealthCenter updated = healthCenterRepository.save(healthCenter);
        return mapToDto(updated);
    }

    @Override
    public void deleteHealthCenter(Long id) {
        HealthCenter healthCenter = healthCenterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("HealthCenter not found with id: " + id));
        healthCenterRepository.delete(healthCenter);
    }

    private HealthCenterDto mapToDto(HealthCenter hc) {
        return HealthCenterDto.builder()
                .id(hc.getId())
                .name(hc.getName())
                .district(hc.getDistrict())
                .location(hc.getLocation())
                .build();
    }
}
