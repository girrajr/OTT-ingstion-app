package com.ott.ingestion.service;

import com.ott.ingestion.config.ProcessingProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

@Service
public class VideoProcessingService {

    private final String storageBasePath;
    private final List<String> resolutions;

    public VideoProcessingService(
            @Value("${storage.base-path}") String storageBasePath,
            ProcessingProperties processingProperties) {

        this.storageBasePath = storageBasePath;
        this.resolutions = processingProperties.getResolutions();
    }


    public void simulateTranscoding(String videoId, String inputFilePath)
            throws IOException, InterruptedException {

        Path processedBase = Paths.get(storageBasePath, "processed", videoId);
        Files.createDirectories(processedBase);

        for (String resolution : resolutions) {

            Path resolutionDir = processedBase.resolve(resolution);
            Files.createDirectories(resolutionDir);

            System.out.println("🔄 Processing " + resolution + " for video " + videoId);

            // simulate chunk creation
            for (int i = 1; i <= 2; i++) {
                Path chunk = resolutionDir.resolve("chunk_" + i + ".ts");
                Files.writeString(
                        chunk,
                        "SIMULATED DATA for " + resolution + " chunk " + i
                );
                Thread.sleep(500); // simulate processing time
            }

            System.out.println("✅ Finished " + resolution + " for video " + videoId);
        }
    }
}
