package com.ott.ingestion.kafka.consumer;

import com.ott.ingestion.event.VideoUploadedEvent;
import com.ott.ingestion.service.AbrPlaylistService;
import com.ott.ingestion.service.FfmpegTranscodingService;
import com.ott.ingestion.service.ResolutionMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class VideoTranscodingConsumer {

    private final FfmpegTranscodingService processingService;
    private final AbrPlaylistService abrPlaylistService;

    public VideoTranscodingConsumer(FfmpegTranscodingService processingService, AbrPlaylistService abrPlaylistService) {
        this.processingService = processingService;
        this.abrPlaylistService = abrPlaylistService;
    }

    @KafkaListener(
            topics = "video.uploaded",
            groupId = "ott-transcoding-group"
    )
    public void consume(VideoUploadedEvent event) throws Exception {

        System.out.println("🎬 START TRANSCODING for " + event.videoId());

        Path inputFile = Paths.get(event.filePath());
        Path outputBase = Paths.get("/storage/processed", event.videoId());
        Files.createDirectories(outputBase);

        for (var entry : ResolutionMapper.MAP.entrySet()) {

            String resolution = entry.getKey();
            int[] dim = entry.getValue();

            Path resolutionDir = outputBase.resolve(resolution);
            Files.createDirectories(resolutionDir);

            System.out.println("⚙️ Transcoding " + resolution);

            processingService.transcode(
                    inputFile,
                    resolutionDir,
                    resolution,
                    dim[0],
                    dim[1]
            );

            System.out.println("✅ Finished " + resolution);
        }

        System.out.println("🎉 ALL RESOLUTIONS READY for " + event.videoId());

        abrPlaylistService.generateMasterPlaylist(
                Paths.get("/storage/processed", event.videoId())
        );
    }


}

