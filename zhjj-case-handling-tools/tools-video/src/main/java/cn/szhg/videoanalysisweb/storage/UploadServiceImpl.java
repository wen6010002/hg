//package cn.szhg.videoanalysisweb.storage;
//
//
//import cn.hutool.core.io.FileUtil;
//import cn.hutool.core.util.IdUtil;
//import cn.szhg.videoanalysisweb.storage.exception.StorageException;
//import jakarta.annotation.PostConstruct;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.core.io.InputStreamResource;
//import org.springframework.http.*;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.*;
//import java.net.URLConnection;
//import java.net.URLEncoder;
//import java.nio.charset.StandardCharsets;
//import java.nio.file.Files;
//import java.nio.file.StandardCopyOption;
//import java.time.LocalDate;
//import java.time.format.DateTimeFormatter;
//import java.util.UUID;
//import java.util.concurrent.TimeUnit;
//import java.util.regex.Matcher;
//import java.util.regex.Pattern;
//
//@Service("uploadService")
//public class UploadServiceImpl implements UploadService {
//
//    @Value("${file-upload.dir-path}")
//    private String dirPath;
//
//    @PostConstruct
//    public void init() {
//        // 判断目录是否存在，不存在时创建
//        File dir = new File(dirPath);
//        if (!FileUtil.exist(dir)) {
//            FileUtil.mkdir(dir);
//        }
//    }
//
//    @Override
//    public String upload(MultipartFile file, String module) {
//        // 文件名：日期.UUID.原文件名.后缀
//        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
//        String uuid = UUID.randomUUID().toString().replaceAll("-", "");
//        String extension = this.getExtension(file);
//
//        String filename;
//        if (file.getOriginalFilename() != null) {
//            filename = date + "." + uuid + "." + file.getOriginalFilename();
//            // 避免重复后缀
//            if (!filename.endsWith("." + extension)) {
//                filename += "." + extension;
//            }
//        } else {
//            filename = date + "." + uuid + "." + extension;
//        }
//
//        this.upload(file, module, filename);
//        return filename;
//    }
//
//    private String getRandomFileName(String extension) {
//        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
//        String uuid = IdUtil.simpleUUID();
//        return date + File.separator + uuid + File.separator + extension;
//    }
//
//
//    @Override
//    public String upload(MultipartFile file, boolean isDir, String... pathItems) {
//        String filename = "";
//        String dirPath = "";
//        if (isDir) {
//            String extension = FileUtil.extName(file.getOriginalFilename());
//            filename = this.getRandomFileName(extension);
//            dirPath = this.getDirPath(pathItems);
//        }
//
//        return "";
//    }
//
//    @Override
//    public String upload(InputStream inputStream, boolean isDir, String... pathItems) {
//        return "";
//    }
//
//    @Override
//    public String getFilePath(String... pathItems) {
//        if (pathItems == null || pathItems.length == 0) {
//            throw new StorageException("文件路径不能为空");
//        }
//        return dirPath + File.separator + String.join(File.separator, pathItems);
//    }
//
//    @Override
//    public String getDirPath(String... dirItems) {
//        if (dirItems == null || dirItems.length == 0) {
//            throw new StorageException("文件路径不能为空");
//        }
//        String dir = dirPath;
//        // 循环创建目录
//        for (String dirItem : dirItems) {
//            dir += File.separator + dirItem;
//            FileUtil.mkdir(dir);
//        }
//        return dir;
//    }
//
//    @Override
//    public InputStream getInputStream(String... pathItems) {
//        // 获取文件路径
//        String filePath = this.getFilePath(pathItems);
//        File file = new File(filePath);
//        if (!file.exists() || !file.isFile()) {
//            return null;
//        }
//        try {
//            return new FileInputStream(file);
//        } catch (FileNotFoundException e) {
//            return null;
//        }
//    }
//
//
//    @Override
//    public ResponseEntity<org.springframework.core.io.Resource> getResponseEntity(String... pathItems) {
//
//        String filePath = this.getFilePath(pathItems);
//        if (!FileUtil.exist(filePath) || !FileUtil.isFile(filePath)) {
//            return ResponseEntity.notFound().build();
//        }
//        // 真实文件名
//        String fileName = pathItems[pathItems.length - 1];
//
//        // 判断文件类型
//        MediaType mediaType = MediaType.APPLICATION_OCTET_STREAM;
//        String type = URLConnection.getFileNameMap().getContentTypeFor(fileName);
//        if (type != null) {
//            mediaType = MediaType.parseMediaType(type);
//        }
//
//        // 读取文件流并返回
//        File file = new File(filePath);
//        InputStreamResource resource;
//        try {
//            resource = new InputStreamResource(new FileInputStream(file));
//        } catch (FileNotFoundException e) {
//            throw new StorageException("文件不存在");
//        }
//        return ResponseEntity.ok()
//                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + URLEncoder.encode(fileName, StandardCharsets.UTF_8) + "\"")
//                .contentLength(file.length())
//                .contentType(mediaType)
//                .body(resource);
//    }
//
//    @Override
//    public boolean remove(String... pathItems) {
//        if (pathItems == null || pathItems.length == 0) {
//            throw new StorageException("文件路径不能为空");
//        }
//        String path = dirPath + File.separator + String.join(File.separator, pathItems);
//        return FileUtil.del(path);
//    }
//
//
//    private String getExtension(MultipartFile file) {
//        String extension = "";
//        if (file.getOriginalFilename() != null) {
//            extension = FileUtil.extName(file.getOriginalFilename());
//        }
//        if (extension.isBlank() && file.getContentType() != null) {
//            extension = FileUtil.extName(file.getContentType());
//        }
//        return extension;
//    }
//}
