package com.ott.ingestion.controller;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/stream")
@CrossOrigin(
        origins = {
                "http://localhost:63342",
                "http://localhost:8080"
        }
)
public class StreamingController {

    private static final String BASE_PATH = "/storage/processed";

    @GetMapping(
        value = "/{videoId}/{resolution}/{fileName}",
        produces = {
            "application/vnd.apple.mpegurl",
            "video/MP2T"
        }
    )
    public ResponseEntity<Resource> stream(
            @PathVariable String videoId,
            @PathVariable String resolution,
            @PathVariable String fileName
    ) {

        Path filePath = Paths.get(
                BASE_PATH,
                videoId,
                resolution,
                fileName
        );

        Resource resource = new FileSystemResource(filePath);

        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }

        MediaType mediaType;

        if (fileName.endsWith(".m3u8")) {
            mediaType = MediaType.parseMediaType("application/vnd.apple.mpegurl");
        } else if (fileName.endsWith(".ts")) {
            mediaType = MediaType.parseMediaType("video/MP2T");
        } else {
            mediaType = MediaType.APPLICATION_OCTET_STREAM;
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CACHE_CONTROL, "no-cache")
                .contentType(mediaType)
                .body(resource);
    }

    @GetMapping(
            value = "/{videoId}/{fileName}",
            produces = "application/vnd.apple.mpegurl"
    )
    public ResponseEntity<Resource> streamMaster(
            @PathVariable String videoId,
            @PathVariable String fileName
    ) {

        Path filePath = Paths.get(
                BASE_PATH,
                videoId,
                fileName
        );

        Resource resource = new FileSystemResource(filePath);

        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CACHE_CONTROL, "no-cache")
                .contentType(MediaType.parseMediaType("application/vnd.apple.mpegurl"))
                .body(resource);
    }

}
