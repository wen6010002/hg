package cn.szhg.base.utils;

import org.springframework.web.multipart.MultipartFile;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Optional;

/**
 * MinIO 直传工具类
 *
 * @author jin
 */
public class MinioDirectUploader {

    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.ALWAYS)
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    public static Boolean upload(MultipartFile file, String uploadUrl) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

        try {
            String originalFilename = file.getOriginalFilename();
            String contentType = Optional.ofNullable(file.getContentType())
                    .filter(ct -> !ct.isBlank())
                    .orElse("application/octet-stream");

            Path tempFile = Files.createTempFile("minio-upload-", "-" + originalFilename);
            try {
                file.transferTo(tempFile);

                if ("application/octet-stream".equals(contentType)) {
                    String detected = Files.probeContentType(tempFile);
                    if (detected != null && !detected.isBlank()) {
                        contentType = detected;
                    }
                }

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(uploadUrl))
                        .PUT(HttpRequest.BodyPublishers.ofFile(tempFile))
                        .header("Content-Type", contentType)
                        .timeout(Duration.ofMinutes(10))
                        .build();

                HttpResponse<Void> response = CLIENT.send(request, HttpResponse.BodyHandlers.discarding());

                // 接受 200 或 204
                if (response.statusCode() != 200 && response.statusCode() != 204) {
                    throw new RuntimeException("MinIO upload failed with status: " + response.statusCode());
                }

                return true;
            } finally {
                Files.deleteIfExists(tempFile);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to upload file to MinIO", e);
        }
    }
}