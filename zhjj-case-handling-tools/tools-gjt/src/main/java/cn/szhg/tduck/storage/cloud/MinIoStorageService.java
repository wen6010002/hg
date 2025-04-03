//package cn.szhg.tduck.storage.cloud;
//
//
//import io.minio.*;
//import cn.szhg.tduck.storage.exception.StorageException;
//
//import java.io.ByteArrayInputStream;
//import java.io.InputStream;
//
///**
// * minio存储服务
// *
// * @author : run
// * @since : 2023-11-01 14:01
// **/
//public class MinIoStorageService extends OssStorageService {
//
//    private MinioClient client;
//
//    public MinIoStorageService(OssStorageConfig config) {
//        this.config = config;
//        //初始化
//        init();
//    }
//
//    private void init() {
//        client = MinioClient.builder()
//                .endpoint(config.getEndpoint())
//                .credentials(config.getAccessKeyId(), config.getAccessKeySecret())
//                .build();
//    }
//
//
//    @Override
//    public String upload(InputStream inputStream, String path) {
//        createBucket(config.getBucketName());
//        try {
//            client.putObject(PutObjectArgs.builder().bucket(config.getBucketName()).object(path).stream(
//                            inputStream, inputStream.available(), -1)
//                    .build());
//        } catch (Exception e) {
//            throw new StorageException("上传文件失败，请检查配置信息", e);
//        }
//        return getBucketAndObjectFilePath(path);
////        return config.getEndpoint() + CommonConstants.URL_SEPARATOR + config.getBucketName() + CommonConstants.URL_SEPARATOR + path;
//    }
//
//    @Override
//    public String upload(byte[] data, String path) {
//        return upload(new ByteArrayInputStream(data), path);
//    }
//
//    /**
//     * 下载文件
//     *
//     * @param url 文件地址
//     * @return 文件
//     */
//    @Override
//    public InputStream downloadInputStream(String url) {
//        InputStream inputStream = null;
//        try {
//            inputStream = getObjectInputStream(getBucketNameByUrl(url), getObjectNameByUrl(url));
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return inputStream;
//    }
//
//    @Override
//    public void delete(String path) {
//        try {
//            client.removeObject(RemoveObjectArgs.builder().bucket(config.getBucketName()).object(path).build());
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    /**
//     * 创建bucket,如果bucket不存在，则创建
//     */
//    public void createBucket(String bucketName) {
//        try {
//            if (!client.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build())) {
//                client.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    /**
//     * 获取⽂件
//     *
//     * @param bucketName bucket名称
//     * @param objectName ⽂件名称
//     * @return ⼆进制流
//     */
//    public InputStream getObjectInputStream(String bucketName, String objectName) throws Exception {
//        return client.getObject(GetObjectArgs.builder().bucket(bucketName).object(objectName).build());
//    }
//
//
//}
