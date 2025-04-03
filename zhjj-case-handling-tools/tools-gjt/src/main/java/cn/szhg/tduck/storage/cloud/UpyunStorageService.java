//package cn.szhg.tduck.storage.cloud;
//
//import cn.hutool.core.util.StrUtil;
//import cn.hutool.http.HttpUtil;
//import com.upyun.RestManager;
//import com.upyun.UpException;
//
//import java.io.ByteArrayInputStream;
//import java.io.ByteArrayOutputStream;
//import java.io.IOException;
//import java.io.InputStream;
//
///**
// * @author : smalljop
// * @description : 又拍云存储
// * @create :  2021/03/25 11:02
// **/
//public class UpyunStorageService extends OssStorageService {
//
//    RestManager manager;
//
//
//    UpyunStorageService(OssStorageConfig config) {
//        this.config = config;
//        this.manager = new RestManager(config.getBucketName(), config.getAccessKeyId(), config.getAccessKeySecret());
//        this.manager.setApiDomain(RestManager.ED_AUTO);
//    }
//
//
//    @Override
//    public String upload(InputStream inputStream, String path) {
//        try {
//            manager.writeFile(fullPath(path), inputStream, null).body();
//            return getUrl(path);
//        } catch (IOException | UpException e) {
//            e.printStackTrace();
//        }
//        return StrUtil.EMPTY;
//    }
//
//    @Override
//    public String upload(byte[] data, String path) {
//        try {
//            manager.writeFile(fullPath(path), data, null).body();
//            return getUrl(path);
//        } catch (IOException | UpException e) {
//            e.printStackTrace();
//        }
//        return StrUtil.EMPTY;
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
//        final ByteArrayOutputStream output = new ByteArrayOutputStream();
//        HttpUtil.download(url, output, false);
//        return new ByteArrayInputStream(output.toByteArray());
//    }
//
//    @Override
//    public void delete(String path) {
//        try {
//            manager.deleteFile(path, null);
//        } catch (IOException | UpException e) {
//            e.printStackTrace();
//        }
//    }
//}
