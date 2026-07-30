package com.mediflow.backend.repository;

import com.mediflow.backend.model.ShelfImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShelfImageRepository extends JpaRepository<ShelfImage, Long> {
}
