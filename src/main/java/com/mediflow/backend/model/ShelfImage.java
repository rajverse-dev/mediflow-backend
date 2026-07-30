package com.mediflow.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "shelf_images")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShelfImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "file_name", nullable = false)
    private String fileName;

    @Column(name = "file_type", nullable = false)
    private String fileType;

    @Column(name = "upload_timestamp", nullable = false)
    private LocalDateTime uploadTimestamp;

    @Column(name = "empty_shelves", columnDefinition = "TEXT")
    private String emptyShelves;

    @Column(name = "low_stock", columnDefinition = "TEXT")
    private String lowStock;

    @Column(name = "missing_medicines", columnDefinition = "TEXT")
    private String missingMedicines;

    @Column(nullable = false)
    private double confidence;

    @PrePersist
    protected void onCreate() {
        uploadTimestamp = LocalDateTime.now();
    }
}
