package cn.szhg.videoanalysisweb.storage;


import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.CharUtil;
import cn.hutool.core.util.IdUtil;
import cn.szhg.videoanalysisweb.storage.exception.StorageException;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service("uploadService")
public class UploadServiceImpl implements UploadService {

    @Value("${file-upload.dir-path:./upload}")
    private String dirPath;
    @Value("${file-upload.remote-url:http://127.0.0.1:9091/download}")
    private String remoteUrl;

    @PostConstruct
    public void init() {
        // 1. 归一化 '/'
        dirPath =FileUtil.getAbsolutePath(FileUtil.normalize(dirPath));
        // 判断目录是否存在，不存在时创建
        File dir = new File(dirPath);
        if (!FileUtil.exist(dir)) {
            FileUtil.mkdir(dir);
        }
    }

    @Override
    public String getUploadPath() {
        return dirPath;
    }

    @Override
    public String getUploadPath(String path) {
        if (path == null || path.isEmpty()) {
            return "";
        }
        return FileUtil.normalize(dirPath + "/" + path);
    }

    @Override
    public String getRemoteUrl() {
        return remoteUrl;
    }

    @Override
    public String getRemoteUrl(String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            return "";
        }
        // 1. 归一化 '/'
        filePath = FileUtil.normalize(filePath);
        return remoteUrl + "/" + filePath;
    }


    @Override
    public String upload(MultipartFile file, String filePath) throws IOException {
        // 1. 归一化 '/'
        filePath = FileUtil.normalize(filePath);

        // 2.根据文件父目录
        String parentPath = getUploadPath() + filePath.substring(0, filePath.lastIndexOf('/'));
        if (FileUtil.exist(parentPath)) {
            FileUtil.mkdir(parentPath);
        }
        // 3. 获取文件路径
        String filePathName = getUploadPath() + '/' + filePath;

        //4. 上传文件
        File filePathFile = new File(filePathName);
        FileUtil.writeFromStream(file.getInputStream(), filePathFile);
        return filePathName;
    }

    @Override
    public String getRandomFileName(String extension) {
        String uuid = IdUtil.simpleUUID();
        return uuid + CharUtil.DOT + extension;
    }


    @Override
    public String upload(InputStream inputStream, String filePath) {
        // 1. 归一化 '/'
        filePath = FileUtil.normalize(filePath);

        // 2.根据文件父目录
        String parentPath = getUploadPath() + '/' + filePath.substring(0, filePath.lastIndexOf('/'));
        if (FileUtil.exist(parentPath)) {
            FileUtil.mkdir(parentPath);
        }
        String realFilePath = getUploadPath() + '/' + filePath;
        //3. 上传文件
        File filePathFile = new File(realFilePath);
        FileUtil.writeFromStream(inputStream, filePathFile);
        return realFilePath;

    }


    @Override
    public InputStream getInputStream(String filePath) {
        // 1. 归一化 '/'
        filePath = FileUtil.normalize(filePath);
        // 获取文件路径
        String fileRealPath = getUploadPath() + '/' + filePath;
        File file = new File(fileRealPath);
        if (!file.exists() || !file.isFile()) {
            return null;
        }
        try {
            return new FileInputStream(file);
        } catch (FileNotFoundException e) {
            return null;
        }
    }


    @Override
    public ResponseEntity<org.springframework.core.io.Resource> getResponseEntity(String filePath) {
        filePath = FileUtil.normalize(filePath);
        String fileRealPath = getUploadPath() + '/' + filePath;
        if (!FileUtil.exist(fileRealPath) || !FileUtil.isFile(fileRealPath)) {
            return ResponseEntity.notFound().build();
        }
        String filename = FileUtil.getName(fileRealPath);

        // 判断文件类型
        MediaType mediaType = MediaType.APPLICATION_OCTET_STREAM;
        String type = URLConnection.getFileNameMap().getContentTypeFor(filename);
        if (type != null) {
            mediaType = MediaType.parseMediaType(type);
        }

        // 读取文件流并返回
        File file = new File(filePath);
        InputStreamResource resource;
        try {
            resource = new InputStreamResource(new FileInputStream(file));
        } catch (FileNotFoundException e) {
            throw new StorageException("文件不存在");
        }
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + URLEncoder.encode(filename, StandardCharsets.UTF_8) + "\"")
                .contentLength(file.length())
                .contentType(mediaType)
                .body(resource);
    }


    @Override
    public boolean remove(String filePath) {
        // 1。归一化 ‘/’
        filePath = FileUtil.normalize(filePath);
        // 获取文件路径
        String path = getUploadPath() + '/' + filePath;
        return FileUtil.del(path);
    }


}
