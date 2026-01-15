package com.ott.ingestion.controller;

import com.ott.ingestion.event.VideoUploadedEvent;
import com.ott.ingestion.kafka.producer.VideoEventProducer;
import com.ott.ingestion.storages.LocalStorageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.Instant;
import java.util.UUID;

@RestController
@RequestMapping("/api/ingest")
public class IngestionController {

    private final LocalStorageService storageService;
    private final VideoEventProducer producer;

    public IngestionController(LocalStorageService storageService,
                               VideoEventProducer producer) {
        this.storageService = storageService;
        this.producer = producer;
    }

    @PostMapping("/video")
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file)
            throws IOException {

        String videoId = UUID.randomUUID().toString();
        String path = storageService.save(file, videoId);

        producer.publish(new VideoUploadedEvent(
                videoId,
                path,
                Instant.now()
        ));

        return ResponseEntity.ok("Uploaded with videoId=" + videoId);
    }
}
