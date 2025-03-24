package cn.szhg.minio;

import io.minio.*;
import io.minio.errors.*;
import jakarta.annotation.Resource;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.io.FilenameUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;


public class MinioServiceImpl implements MinioService {
    private static final Logger logger = LoggerFactory.getLogger(MinioService.class);

    private String bucketName;

    private String endPoint;

    private String accessKey;

    private String accessSecret;

    private MinioClient minioClient;

    public MinioServiceImpl(String endPoint, String accessKey, String accessSecret, String bucketName) {
        this.endPoint = endPoint;
        this.accessKey = accessKey;
        this.accessSecret = accessSecret;
        this.bucketName = bucketName;
        this.minioClient = MinioClient.builder()
                .endpoint(this.endPoint)
                .credentials(this.accessKey, this.accessSecret)
                .build();
        // 判断 bucket 是否存在，不存在时创建
        BucketExistsArgs bucketExistsArgs = BucketExistsArgs.builder()
                .bucket(bucketName)
                .build();
        try {
            if (!minioClient.bucketExists(bucketExistsArgs)) {
                MakeBucketArgs makeBucketArgs = MakeBucketArgs.builder()
                        .bucket(bucketName)
                        .build();
                minioClient.makeBucket(makeBucketArgs);
                logger.info("创建 bucket，名称：{}", bucketName);
            } else {
                logger.info("已创建 bucket, 名称：{}", bucketName);
            }
        } catch (Exception e) {
            logger.error("创建minio bucket({}),失败:{}", bucketName, e.getMessage());
            e.printStackTrace();

        }
    }

    /**
     * 上传文件并随机生成对应的文件名
     */
    @Override
    public String put(MultipartFile file) throws Exception {
        // 文件名：日期.UUID.原文件名.后缀
        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String uuid = UUID.randomUUID().toString().replaceAll("-", "");
        String extension = this.getExtension(file);

        String filename;
        if (file.getOriginalFilename() != null) {
            filename = date + "." + uuid + "." + file.getOriginalFilename();
            // 避免重复后缀
            if (!filename.endsWith("." + extension)) {
                filename += "." + extension;
            }
        } else {
            filename = date + "." + uuid + "." + extension;
        }


        put(bucketName, filename, file);
        return filename;
    }

    /**
     * 根据文件名获取文件
     */
    @Override
    public InputStream get(String fileName) throws Exception {
        return get(bucketName, fileName);
    }

    @Override
    public ResponseEntity<org.springframework.core.io.Resource> download(String name) throws Exception {
        // 判断文件类型
        MediaType mediaType = MediaType.APPLICATION_OCTET_STREAM;
        String type = URLConnection.getFileNameMap().getContentTypeFor(name);
        if (type != null) {
            mediaType = MediaType.parseMediaType(type);
        }

        // 缓存 获取文件流
        InputStream inputStream = this.get(name);
        ByteArrayResource resource = new ByteArrayResource(inputStream.readAllBytes());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + URLEncoder.encode(name, StandardCharsets.UTF_8) + "\"")
                .contentLength(resource.contentLength())
                .contentType(mediaType)
                .body(resource);
    }

    @Override
    public void put(String bucketName, String fileName, MultipartFile file) throws Exception {
        // 上传文件
        PutObjectArgs putObjectArgs = PutObjectArgs.builder()
                .bucket(bucketName)
                .object(fileName)
                .stream(file.getInputStream(), file.getSize(), PutObjectArgs.MIN_MULTIPART_SIZE)
                .build();
        minioClient.putObject(putObjectArgs);
        logger.info("上传文件，bucket：{}，文件：{}", bucketName, fileName);
    }

    @Override
    public void put(String bucketName, String fileName, InputStream inputStream, int size) throws Exception {
        // 上传文件
        PutObjectArgs putObjectArgs = PutObjectArgs.builder()
                .bucket(bucketName)
                .object(fileName)
                .stream(inputStream, size, PutObjectArgs.MIN_MULTIPART_SIZE)
                .build();
        minioClient.putObject(putObjectArgs);
        logger.info("上传文件，bucket：{}，文件：{}", bucketName, fileName);
    }

    @Override
    public InputStream get(String bucketName, String fileName) throws Exception {
        // 获取内容
        GetObjectArgs args = GetObjectArgs.builder()
                .bucket(bucketName)
                .object(fileName)
                .build();
        return minioClient.getObject(args);
    }

    @Override
    public void remove(String bucketName, String fileName) throws Exception {
        RemoveObjectArgs args = RemoveObjectArgs.builder()
                .bucket(bucketName)
                .object(fileName)
                .build();
        minioClient.removeObject(args);
        logger.info("删除文件，bucket：{}，文件：{}", bucketName, fileName);
    }

    private String getExtension(MultipartFile file) {
        String extension = "";
        if (file.getOriginalFilename() != null) {
            extension = FilenameUtils.getExtension(file.getOriginalFilename());
        }
        if (extension.isBlank() && file.getContentType() != null) {
            extension = file.getContentType().substring(file.getContentType().lastIndexOf('/') + 1);
        }
        return extension;
    }
}
