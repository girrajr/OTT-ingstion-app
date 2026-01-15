package com.ott.ingestion.service;

import java.util.Map;

public class AbrProfile {

    public static final Map<String, AbrVariant> VARIANTS = Map.of(
        "240p", new AbrVariant(426, 240, 400_000),
        "360p", new AbrVariant(640, 360, 800_000),
        "720p", new AbrVariant(1280, 720, 2_800_000),
        "1080p", new AbrVariant(1920, 1080, 5_000_000)
    );

    public record AbrVariant(int width, int height, int bandwidth) {}
}
