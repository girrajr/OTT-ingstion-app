package com.ott.ingestion.kafka.producer;

import com.ott.ingestion.event.VideoUploadedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class VideoEventProducer {

    private final KafkaTemplate<String, VideoUploadedEvent> kafkaTemplate;

    public VideoEventProducer(KafkaTemplate<String, VideoUploadedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(VideoUploadedEvent event) {
        kafkaTemplate.send("video.uploaded", event.videoId(), event);
    }
}
