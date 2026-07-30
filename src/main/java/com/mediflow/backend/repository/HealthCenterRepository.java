package com.mediflow.backend.repository;

import com.mediflow.backend.model.HealthCenter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HealthCenterRepository extends JpaRepository<HealthCenter, Long> {
    Optional<HealthCenter> findByName(String name);
}
