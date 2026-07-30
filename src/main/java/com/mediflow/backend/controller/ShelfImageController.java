package com.mediflow.backend.controller;

import com.mediflow.backend.model.ShelfImage;
import com.mediflow.backend.repository.ShelfImageRepository;
import com.mediflow.backend.service.GemmaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/reports/shelf-upload")
public class ShelfImageController {

    private final ShelfImageRepository shelfImageRepository;
    private final GemmaService gemmaService;

    @Autowired
    public ShelfImageController(ShelfImageRepository shelfImageRepository, GemmaService gemmaService) {
        this.shelfImageRepository = shelfImageRepository;
        this.gemmaService = gemmaService;
    }

    @PostMapping
    public ResponseEntity<?> uploadShelfImage(@RequestParam("image") MultipartFile file) {
        if (file.isEmpty()) {
            return new ResponseEntity<>("Uploaded file is empty.", HttpStatus.BAD_REQUEST);
        }

        try {
            byte[] bytes = file.getBytes();
            
            ShelfImage shelfImage = gemmaService.analyzeShelfImage(
                    bytes, 
                    file.getOriginalFilename(), 
                    file.getContentType()
            );

            ShelfImage saved = shelfImageRepository.save(shelfImage);
            return ResponseEntity.ok(saved);

        } catch (IOException e) {
            e.printStackTrace();
            return new ResponseEntity<>("Failed to read uploaded file.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
