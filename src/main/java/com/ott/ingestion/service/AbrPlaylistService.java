package com.ott.ingestion.service;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class AbrPlaylistService {

    public void generateMasterPlaylist(Path baseDir) throws IOException {

        StringBuilder sb = new StringBuilder();
        sb.append("#EXTM3U\n");
        sb.append("#EXT-X-VERSION:3\n");

        AbrProfile.VARIANTS.forEach((resolution, variant) -> {
            sb.append("#EXT-X-STREAM-INF:")
              .append("BANDWIDTH=").append(variant.bandwidth())
              .append(",RESOLUTION=")
              .append(variant.width()).append("x").append(variant.height())
              .append("\n")
              .append(resolution).append("/playlist.m3u8\n");
        });

        Files.writeString(baseDir.resolve("master.m3u8"), sb.toString());
    }
}
