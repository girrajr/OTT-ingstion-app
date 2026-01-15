package com.ott.ingestion.service;

import java.util.Map;

public class ResolutionMapper {

    public static final Map<String, int[]> MAP = Map.of(
            "240p", new int[]{426, 240},
            "360p", new int[]{640, 360},
            "720p", new int[]{1280, 720},
            "1080p", new int[]{1920, 1080}
    );
}
