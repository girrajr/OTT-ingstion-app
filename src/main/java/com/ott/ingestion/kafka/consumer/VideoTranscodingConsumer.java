package com.ott.ingestion.kafka.consumer;

import com.ott.ingestion.event.VideoUploadedEvent;
import com.ott.ingestion.service.VideoProcessingService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class VideoTranscodingConsumer {

    private final VideoProcessingService processingService;

    public VideoTranscodingConsumer(VideoProcessingService processingService) {
        this.processingService = processingService;
    }

    @KafkaListener(
            topics = "video.uploaded",
            groupId = "ott-transcoding-group"
    )
    public void consume(VideoUploadedEvent event) throws Exception {

        System.out.println("🎬 START transcoding simulation for " + event.videoId());

        processingService.simulateTranscoding(
                event.videoId(),
                event.filePath()
        );

        System.out.println("🎉 ALL resolutions processed for " + event.videoId());
    }
}
/*@Service
public class VideoTranscodingConsumer {

    @KafkaListener(
        topics = "video.uploaded",
        groupId = "ott-transcoding-group"
    )
    public void consume(VideoUploadedEvent event) throws InterruptedException {

        System.out.println("🎬 Received video for transcoding:");
        System.out.println("   VideoId   : " + event.videoId());
        System.out.println("   FilePath  : " + event.filePath());
        System.out.println("   UploadedAt: " + event.uploadedAt());

        // Simulate heavy processing
        Thread.sleep(3000);

        System.out.println("✅ Transcoding completed for videoId=" + event.videoId());
    }
}*/
