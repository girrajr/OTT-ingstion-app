package com.ott.ingestion.storages;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;

@Service
public class LocalStorageService {

    @Value("${storage.base-path}")
    private String basePath;

    public String save(MultipartFile file, String videoId) throws IOException {

        Path dir = Paths.get(basePath);
        Files.createDirectories(dir);

        Path path = dir.resolve(videoId + "-" + file.getOriginalFilename());
        Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

        return path.toAbsolutePath().toString();
    }
}
