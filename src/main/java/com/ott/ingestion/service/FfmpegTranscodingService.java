package com.ott.ingestion.service;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

@Service
public class FfmpegTranscodingService {

    public void transcode(
            Path inputFile,
            Path outputDir,
            String resolution,
            int width,
            int height
    ) throws IOException, InterruptedException {

        String outputFile =
                outputDir.resolve("output_" + resolution + ".mp4").toString();

        List<String> command = List.of(
                "ffmpeg",
                "-y",
                "-i", inputFile.toString(),
                "-vf", "scale=" + width + ":" + height,
                "-c:v", "libx264",
                "-preset", "veryfast",
                "-crf", "23",
                outputFile
        );


        ProcessBuilder pb = new ProcessBuilder(command);
        pb.inheritIO(); // show ffmpeg logs

        Process process = pb.start();
        int exitCode = process.waitFor();

        if (exitCode != 0) {
            throw new RuntimeException("FFmpeg failed for " + resolution);
        }
    }
}
