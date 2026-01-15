package com.ott.ingestion.event;

import java.time.Instant;

public record VideoUploadedEvent(
        String videoId,
        String filePath,
        Instant uploadedAt
) {}
