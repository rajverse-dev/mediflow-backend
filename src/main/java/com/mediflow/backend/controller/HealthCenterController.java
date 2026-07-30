package com.mediflow.backend.controller;

import com.mediflow.backend.dto.HealthCenterDto;
import com.mediflow.backend.service.HealthCenterService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/healthcenters")
public class HealthCenterController {

    private final HealthCenterService healthCenterService;

    @Autowired
    public HealthCenterController(HealthCenterService healthCenterService) {
        this.healthCenterService = healthCenterService;
    }

    @PostMapping
    public ResponseEntity<HealthCenterDto> createHealthCenter(@Valid @RequestBody HealthCenterDto dto) {
        HealthCenterDto saved = healthCenterService.saveHealthCenter(dto);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<HealthCenterDto>> getAllHealthCenters() {
        List<HealthCenterDto> list = healthCenterService.getAllHealthCenters();
        return ResponseEntity.ok(list);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HealthCenterDto> updateHealthCenter(
            @PathVariable Long id, 
            @Valid @RequestBody HealthCenterDto dto) {
        HealthCenterDto updated = healthCenterService.updateHealthCenter(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHealthCenter(@PathVariable Long id) {
        healthCenterService.deleteHealthCenter(id);
        return ResponseEntity.noContent().build();
    }
}
