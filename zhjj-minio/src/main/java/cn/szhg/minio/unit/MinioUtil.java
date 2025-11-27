package cn.szhg.minio.unit;

import cn.hutool.core.date.DateUtil;
import cn.szhg.api.minio.data.response.UploadResponse;
import cn.szhg.minio.domain.constant.Constant;
import cn.szhg.minio.domain.service.CommonFileService;
import cn.szhg.minio.entity.CommonFile;
import io.minio.*;
import io.minio.errors.ErrorResponseException;
import io.minio.errors.MinioException;
import io.minio.http.Method;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Random;

/**
 * &#064;Description
 * &#064;Author  skipper
 * &#064;Date  2023/6/14 10:15
 *
 * @author jin
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MinioUtil {

    private final MinioClient minioClient;


    private final CommonFileService commonFileService;


    /**
     * 获取预览的url
     *
     * @param fileName   文件名称
     * @param bucketName 桶名称
     * @return 预览路径
     */
    public String getPreviewUrl(String fileName, String uri, String bucketName) throws Exception {
        try {
            if (uri == null) {
                uri = "";
            }
            System.out.println(fileName + "   " + bucketName + "   " + uri);
            fileName = uri + fileName;
            GetPresignedObjectUrlArgs urlArgs = GetPresignedObjectUrlArgs.builder().bucket(bucketName).object(fileName)
                    .method(Method.GET).expiry(24 * 60 * 60).build();
            String ObjectUrl = minioClient.getPresignedObjectUrl(urlArgs);
            // 1. Base64 编码
            String base64Encoded = Base64.getEncoder()
                    .encodeToString(ObjectUrl.getBytes(StandardCharsets.UTF_8));

            // 2. URL 编码（兼容 JavaScript 的 encodeURIComponent）
            String urlEncoded = URLEncoder.encode(base64Encoded, StandardCharsets.UTF_8)
                    .replace("+", "%20"); // 将加号替换为 %20，与 JS 行为一致
            // 3. 拼接完整 URL
            return Constant.BUCKET_NAME + urlEncoded;
        } catch (Exception e) {
            throw new Exception("获取预览链接失败" + e.getMessage());
        }
    }

    public String getDownloadObjectUrl(String bucketName, String fileName) {
        int expiry = 24 * 60 * 60;
        try {
            GetPresignedObjectUrlArgs urlArgs = GetPresignedObjectUrlArgs.builder().bucket(bucketName).object(fileName)
                    .method(Method.GET).expiry(expiry).build();
            return minioClient.getPresignedObjectUrl(urlArgs);
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return null;
    }

    /**
     * 创建bucket
     *
     * @param bucketName 桶名称
     */
    public void createBucket(String bucketName) throws Exception {
        if (!minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build())) {
            minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
        }
    }

//    /**
//     * 上传文件
//     *
//     * @param file       文件对象
//     * @param bucketName 桶名称
//     * @param pre        文件的存储路径 如:/xxxx/2025/
//     * @return UploadResponse
//     */
//    public UploadResponse uploadFile(MultipartFile file, String bucketName, String pre) throws Exception {
//        //判断文件是否为空
//        if (null == file || 0 == file.getSize()) {
//            return null;
//        }
//        //判断存储桶是否存在  不存在则创建
//        createBucket(bucketName);
//        //文件名
//        String originalFilename = file.getOriginalFilename();
//        //新的文件名 = 时间戳_随机数.后缀名
//        assert originalFilename != null;
//        long now = System.currentTimeMillis() / 1000;
//        if (pre == null) {
//            pre = "";
//        }
//        String fileName = pre + DateUtil.format(DateUtil.date(), "yyyyMMdd") + "_" + now + "_" + new Random().nextInt(1000) +
//                originalFilename.substring(originalFilename.lastIndexOf("."));
//        //开始上传
//        log.info("file压缩前大小:{}", file.getSize());
//        long maxSize = 1024L * 1024L;
//        if (file.getSize() > maxSize && isImageFile(fileName)) {
//            // 对图片就行压缩
//            FileItemFactory fileItemFactory = new DiskFileItemFactory();
//            FileItem fileItem = fileItemFactory.createItem(fileName, "text/plain", true, fileName);
//            OutputStream outputStream = fileItem.getOutputStream();
//            Thumbnails.of(file.getInputStream()).scale(1f).outputFormat(originalFilename.substring(originalFilename.lastIndexOf(".") + 1)).outputQuality(0.25f).toOutputStream(outputStream);
//            file = new CommonsMultipartFile(fileItem);
//        }
//        log.info("file压缩后大小:{}", file.getSize());
//        minioClient.putObject(
//                PutObjectArgs.builder().bucket(bucketName).object(fileName).stream(
//                                file.getInputStream(), file.getSize(), -1)
//                        .contentType(file.getContentType())
//                        .build());
//        return new UploadResponse().setMinioFileName(fileName).setBucketName(bucketName);
//    }

    private boolean isImageFile(String fileExtension) {
        return fileExtension.equals("jpg") || fileExtension.equals("jpeg") || fileExtension.equals("png") || fileExtension.equals("gif");
    }

    /**
     * 获取上传文件预签名URL
     *
     * @param bucketName 桶名称
     * @param originalFileName   文件名称
     * @param uri        请求路径
     * @param mainId     主键ID
     * @return 预签名URL
     */
    @Transactional(rollbackFor = Exception.class)
    public UploadResponse requestUploadUrl(String bucketName, String originalFileName, String uri, Long mainId) {
        // 安全生成唯一文件名
        long now = System.currentTimeMillis() / 1000;
        if (uri == null) {
            uri = "";
        }
        String fileType =  originalFileName.substring(originalFileName.lastIndexOf(".") + 1);
        if(!uri.isEmpty() && !uri.endsWith("/")){
            uri = uri + "/";
        }
        String fileName = uri + DateUtil.format(DateUtil.date(), "yyyyMMdd") + "_" + now + "_" + new Random().nextInt(1000) + "." + fileType;

        CommonFile commonFile = new CommonFile().setOriginalFileName(originalFileName).setNickname(fileName).setBucketName(bucketName).setMainId(mainId).setType(fileType);
        //插入数据到数据库通用文件表
        boolean save = commonFileService.save(commonFile);
        if (!save) {
            throw new RuntimeException("保存文件失败");
        }

        // 3. 生成预签名 PUT URL（有效期 10 分钟）
        try {
            String uploadUrl = minioClient.getPresignedObjectUrl(
                    GetPresignedObjectUrlArgs.builder()
                            .method(Method.PUT)
                            .bucket(bucketName)
                            .object(fileName)
                            .expiry(600)
                            .build()
            );
            return new UploadResponse(uploadUrl, commonFile.getId());
        } catch (Exception e) {
            log.error("Generate presigned URL failed", e);
            throw new RuntimeException("Failed to generate upload URL", e);
        }
    }

    /**
     * 获取⽂件
     *
     * @param bucketName bucket名称
     * @param objectName ⽂件名称
     * @return ⼆进制流
     */
    public InputStream getObject(String bucketName, String objectName) throws Exception {
        return minioClient.getObject(GetObjectArgs.builder().bucket(bucketName).object(objectName).build());
    }

    /**
     * 删除⽂件
     *
     * @param fileId 文件Id
     */
    public Boolean removeObject(String fileId) {
        CommonFile file = commonFileService.getById(fileId);
        if (file == null) {
            return Boolean.FALSE;
        }
        try {
            minioClient.removeObject(RemoveObjectArgs.builder().bucket(file.getBucketName()).object(file.getNickname()).build());
            commonFileService.removeById(fileId);
        } catch (Exception e) {
            log.error("删除失败", e);
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

//    /**
//     * 删除⽂件
//     *
//     * @param bucketName bucket名称
//     * @param uri        ⽂件地址
//     * @param objectName ⽂件名称
//     * @throws Exception <a href="https://docs.minio.io/cn/java-minioClient-apireference.html#removeObject">...</a>
//     */
//    public Boolean removeObject(String objectName, String uri, String bucketName) {
//        objectName = uri + objectName;
//        log.info("删除桶 {} 下的 {} 文件", bucketName, objectName);
//        try {
//            minioClient.removeObject(RemoveObjectArgs.builder().bucket(bucketName).object(objectName).build());
//
//        } catch (Exception e) {
//            log.error("删除失败", e);
//            return Boolean.FALSE;
//        }
//        return Boolean.TRUE;
//    }

//    /**
//     * 删除多个⽂件
//     *
//     * @param bucketName bucket名称
//     * @param objectName ⽂件名称 多个文件以逗号（,）分隔
//     * @throws Exception <a href="https://docs.minio.io/cn/java-minioClient-apireference.html#removeObject">...</a>
//     */
//    public void removeObjects(String bucketName, String objectName) throws Exception {
//        String[] objectNames = null;
//        if (objectName.contains(",")) {
//            objectNames = objectName.split(",");
//        } else {
//            objectNames = new String[]{objectName};
//        }
//        for (String name : objectNames) {
//            this.removeObject(bucketName, name);
//        }
//    }


//    /**
//     * 获取全部bucket
//     *
//     * @return
//     */
//    public List<Bucket> getAllBuckets() throws Exception {
//        return minioClient.listBuckets();
//    }

//    /**
//     * 根据bucketName获取信息
//     *
//     * @param bucketName bucket名称
//     */
//    public Optional<Bucket> getBucket(String bucketName) throws IOException, InvalidKeyException, NoSuchAlgorithmException, InsufficientDataException, InvalidResponseException, InternalException, ErrorResponseException, ServerException, XmlParserException, ServerException {
//        return minioClient.listBuckets().stream().filter(b -> b.name().equals(bucketName)).findFirst();
//    }

//    /**
//     * 根据bucketName删除信息
//     *
//     * @param bucketName bucket名称
//     */
//    public void removeBucket(String bucketName) throws Exception {
//        minioClient.removeBucket(RemoveBucketArgs.builder().bucket(bucketName).build());
//    }
//
//    /**
//     * 获取⽂件外链
//     *
//     * @param bucketName bucket名称
//     * @param objectName ⽂件名称
//     * @param expires    过期时间 <=7
//     * @return url
//     */
//    public String getObjectURL(String bucketName, String objectName, Integer expires) throws Exception {
//        return minioClient.getPresignedObjectUrl(GetPresignedObjectUrlArgs.builder().bucket(bucketName).object(objectName).expiry(expires).build());
//    }


//    /**
//     * 获取⽂件信息
//     *
//     * @param bucketName bucket名称
//     * @param objectName ⽂件名称
//     * @throws Exception https://docs.minio.io/cn/java-minioClient-api-reference.html#statObject
//     */
//    public StatObjectResponse getObjectInfo(String bucketName, String objectName) throws Exception {
//        return minioClient.statObject(StatObjectArgs.builder().bucket(bucketName).object(objectName).build());
//    }


//
//    /***
//     * 上传视频
//     * @param file 文件对象
//     * @param bucketName 桶名称
//     * @return UploadResponse
//     */
//    public UploadResponse uploadVideo(MultipartFile file, String bucketName,String pre) throws Exception {
//        //判断文件是否为空
//        if (null == file || 0 == file.getSize()) {
//            return null;
//        }
//        //判断存储桶是否存在  不存在则创建
//        createBucket(bucketName);
//        //文件名
//        String originalFilename = file.getOriginalFilename();
//        //新的文件名 = 时间戳_随机数.后缀名
//        assert originalFilename != null;
//        long now = System.currentTimeMillis() / 1000;
//        if (pre == null){
//            pre = "";
//        }
//        String fileName = pre + DateUtil.format(DateUtil.date(), "yyyyMMdd") + "_" + now + "_" + new Random().nextInt(1000) +
//                ((originalFilename.lastIndexOf(".") == -1) ? "" : originalFilename.substring(originalFilename.lastIndexOf(".")));
//        //开始上传
//        log.info("file大小:{}", file.getSize());
//        minioClient.putObject(
//                PutObjectArgs.builder().bucket(bucketName).object(fileName).stream(
//                                file.getInputStream(), file.getSize(), -1)
//                        .contentType("video/mp4")
//                        .build());
//        String url = minioProperties.getEndpoint() + "/" + bucketName + "/" + fileName;
//        String urlHost = minioProperties.getNginxHost() + "/" + bucketName + "/" + fileName;
//        return new UploadResponse(url, urlHost);
//    }

    /**
     * 文件下载
     *
     * @param fileName 文件名
     */
    public void fileDownload(String fileName, String bucketName, String uri, HttpServletResponse response) {
        InputStream inputStream = null;
        OutputStream outputStream = null;
        try {
            if (StringUtils.isBlank(fileName)) {
                response.setHeader("Content-type", "text/html;charset=UTF-8");
                String data = "文件下载失败";
                OutputStream ps = response.getOutputStream();
                ps.write(data.getBytes(StandardCharsets.UTF_8));
                return;
            }
            if (uri == null) {
                uri = "";
            }
            fileName = uri + fileName;

            outputStream = response.getOutputStream();
            // 获取文件对象
            inputStream = getObject(bucketName, fileName);


            byte[] buf = new byte[1024];
            int length = 0;
            response.reset();
            response.setHeader("Content-Disposition", "attachment;filename=" +
                    URLEncoder.encode(fileName.substring(fileName.lastIndexOf("/") + 1), StandardCharsets.UTF_8));
            response.setContentType("application/octet-stream");
            response.setCharacterEncoding("UTF-8");
            double percentage = 0.0;
            int total = 9378 * 1024;
            // 输出文件
            while ((length = inputStream.read(buf)) > 0) {
                outputStream.write(buf, 0, length);
                percentage = percentage + (length * 1.0) / total;
            }
            inputStream.close();
        } catch (Throwable ex) {
            ex.printStackTrace();
            response.setHeader("Content-type", "text/html;charset=UTF-8");
            String data = "文件下载失败";
            try {
                OutputStream ps = response.getOutputStream();
                ps.write(data.getBytes(StandardCharsets.UTF_8));
            } catch (IOException e) {
                e.printStackTrace();
            }
        } finally {
            try {
                outputStream.close();
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


    public boolean isExist(String bucketName, String fileName, String uri) {
        String objectName = uri + fileName;

        try {
            StatObjectResponse stat = minioClient.statObject(
                    StatObjectArgs.builder()
                            .bucket(bucketName)
                            .object(objectName)
                            .build()
            );
            // 如果成功获取元数据，说明对象存在
            return true;
        } catch (ErrorResponseException e) {
            // 这是 MinIO 返回的明确错误
            return !("NoSuchKey".equals(e.errorResponse().code()) || "NoSuchBucket".equals(e.errorResponse().code()));
        } catch (MinioException | IOException | InvalidKeyException | NoSuchAlgorithmException e) {
            // 网络问题、配置错误等，属于系统异常，不应返回 false
            return true;
        }
    }
}
