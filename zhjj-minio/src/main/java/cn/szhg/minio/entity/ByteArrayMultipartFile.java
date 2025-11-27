package cn.szhg.minio.entity;

import org.jetbrains.annotations.NotNull;
import org.springframework.web.multipart.MultipartFile;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * 字节数组MultipartFile实现类
 *
 * @author jin
 */
public class ByteArrayMultipartFile implements MultipartFile {

    private final byte[] bytes;
    private final String originalFilename;
    private final String contentType;

    public ByteArrayMultipartFile(byte[] bytes, String originalFilename) {
        this(bytes, originalFilename, null);
    }

    public ByteArrayMultipartFile(byte[] bytes, String originalFilename, String contentType) {
        this.bytes = bytes != null ? bytes : new byte[0];
        this.originalFilename = originalFilename;
        this.contentType = contentType;
    }

    @Override
    public String getName() {
        return "file";
    }

    @Override
    public String getOriginalFilename() {
        return originalFilename;
    }

    @Override
    public String getContentType() {
        return contentType != null ? contentType : "application/octet-stream";
    }

    @Override
    public boolean isEmpty() {
        return bytes.length == 0;
    }

    @Override
    public long getSize() {
        return bytes.length;
    }

    @NotNull
    @Override
    public byte[] getBytes() throws IOException {
        return bytes;
    }

    @NotNull
    @Override
    public InputStream getInputStream() throws IOException {
        return new ByteArrayInputStream(bytes);
    }

    @Override
    public void transferTo(@NotNull java.io.File dest) throws IOException, IllegalStateException {
        // 如果 minioUtil 内部调用了 transferTo，可选择实现或抛异常
        throw new UnsupportedOperationException("transferTo not supported in ByteArrayMultipartFile");
    }
}