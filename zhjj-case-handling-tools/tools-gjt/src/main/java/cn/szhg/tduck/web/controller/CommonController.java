//package cn.szhg.tduck.web.controller;
//
//import cn.hutool.core.collection.CollectionUtil;
//import cn.hutool.core.date.DateUtil;
//import cn.hutool.core.date.TimeInterval;
//import cn.hutool.core.io.FileUtil;
//import cn.hutool.core.io.IoUtil;
//import cn.hutool.core.thread.ThreadUtil;
//import cn.hutool.core.util.*;
//import cn.hutool.http.HttpUtil;
//
//
//import cn.szhg.tduck.common.util.AsyncProcessUtils;
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.storage.cloud.OssStorageFactory;
//import cn.szhg.tduck.storage.struct.UploadResultStruct;
//import cn.szhg.tduck.storage.util.StorageUtils;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.ByteArrayOutputStream;
//import java.io.IOException;
//import java.io.InputStream;
//import java.io.OutputStream;
//import java.net.URLEncoder;
//import java.nio.charset.StandardCharsets;
//import java.util.ArrayList;
//import java.util.List;
//
///**
// * 通用接口
// *
// * @author : smalljop
// * @description : 通用
// * @create :  2021/06/08 15:32
// **/
//@Tag(name = "通用接口模块")
//@Slf4j
//@RestController
//
//@RequestMapping("/common")
//public class CommonController {
//
//
//
//    /**
//     * 获取异步处理进度
//     *
//     * @param key 唯一标识
//     */
//    @Operation(summary = "获取异步处理进度")
//    @GetMapping("/process")
//    public Result<?> getProcess(@RequestParam String key) {
//        return Result.success(AsyncProcessUtils.getProcess(key));
//    }
//
//    /**
//     * 上传
//     *
//     * @param file 文件
//     * @return url
//     */
//    @Operation(summary = "上传")
//    @PostMapping("/upload")
//    public Result<?> commonUpload(@RequestParam("file") MultipartFile file) throws IOException {
//        if (!file.isEmpty()) {
//            String path = IdUtil.simpleUUID() + CharUtil.DOT + FileUtil.extName(file.getOriginalFilename());
//            String url = OssStorageFactory.getStorageService().upload(file.getInputStream(), path);
//            return Result.success(url);
//        }
//        return Result.failed("上传文件异常，请联系管理员");
//    }
//
//    /**
//     * 移除
//     *
//     * @param struct 文件
//     * @return 是否成功移除
//     */
//    @Operation(summary = "移除")
//    @PostMapping("/remove")
//    public Result<?> commonDelete(@RequestBody UploadResultStruct struct) {
//        if (ObjectUtil.isNotNull(struct) && StrUtil.isNotBlank(struct.getUrl())) {
//            OssStorageFactory.getStorageService().delete(struct.getUrl());
//            return Result.success(true);
//        }
//        return Result.failed("移除文件异常，请联系管理员");
//    }
//
//    /**
//     * 根据uploadResultStructList下载文件
//     *
//     * @param uploadResultStructList 文件内容
//     * @return uuid
//     */
//    @Operation(summary = "根据uploadResultStructList下载文件")
//    @PostMapping("/download/multiple")
//    public Result<?> downloadMultipleFileByUploadList(@RequestBody List<UploadResultStruct> uploadResultStructList) {
//        String uuid = IdUtil.simpleUUID();
//        if (CollectionUtil.isEmpty(uploadResultStructList)) {
//            return Result.failed("没有文件可下载");
//        }
//        ThreadUtil.execAsync(() -> {
//            TimeInterval timer = DateUtil.timer();
//            List<String> paths = new ArrayList<>();
//            List<InputStream> ins = new ArrayList<>();
//            try {
//                uploadResultStructList.forEach(uFile -> {
//                    int index = 0;
//                    if (StrUtil.isNotBlank(uFile.getUrl())) {
//                        paths.add(String.valueOf(uFile.getUid()) + CharUtil.DASHED + uFile.getName());
//                        byte[] bytes = HttpUtil.downloadBytes(uFile.getUrl());
//                        ins.add(IoUtil.toStream(bytes));
//                    }
//                    AsyncProcessUtils.setProcess(uuid, ++index / uploadResultStructList.size());
//                });
//
//                if (!paths.isEmpty() || !ins.isEmpty()) {
//                    AsyncProcessUtils.setProcess(uuid, 1);
//                    // 压缩上传oss
//                    ByteArrayOutputStream zipOutputStream = new ByteArrayOutputStream();
//                    ZipUtil.zip(zipOutputStream, paths.toArray(new String[]{}), ins.toArray(new InputStream[]{}));
//                    String downloadUrl = OssStorageFactory.getStorageService().upload(zipOutputStream.toByteArray(), StorageUtils.generateFileName("download", ".zip"));
//                    AsyncProcessUtils.setProcess(uuid, downloadUrl);
//                    log.info("export file cost time: {}", timer.interval());
//                }
//            } catch (Exception e) {
//                log.error("download file", e);
//            }
//        });
//        return Result.success(uuid);
//    }
//
//    /**
//     * 根据uploadResultStructList下载文件
//     *
//     * @param uploadResultStruct 文件内容
//     */
//    @Operation(summary = "根据uploadResultStructList下载文件")
//    @PostMapping("/download/single")
//    public void downloadSingleFileByUploadList(@RequestBody UploadResultStruct uploadResultStruct, HttpServletResponse response) {
//        InputStream inputStream;
//        OutputStream outputStream;
//        System.out.println("downloadSingleFileByUploadList" + uploadResultStruct.toString());
//        try {
//            if (StrUtil.isBlank(uploadResultStruct.getUrl())) {
//                response.setHeader("Content-type", "text/html;charset=UTF-8");
//                String data = "文件下载失败";
//                OutputStream ps = response.getOutputStream();
//                ps.write(data.getBytes(StandardCharsets.UTF_8));
//                return;
//            }
//            outputStream = response.getOutputStream();
//            // 获取文件对象
//            inputStream = OssStorageFactory.getStorageService().downloadInputStream(uploadResultStruct.getUrl());
//
//
//            byte[] buf = new byte[1024];
//            int length;
//            response.reset();
//            response.setHeader("Content-Disposition", "attachment;filename=" +
//                    URLEncoder.encode(uploadResultStruct.getName().substring(uploadResultStruct.getName().lastIndexOf("/") + 1), "UTF-8"));
//            response.setContentType("application/octet-stream");
//            response.setCharacterEncoding("UTF-8");
//
//            // todo SSE向前端发送实时通知；存储文件大小
//            double percentage = 0.0;
//            int total = 9378 * 1024;
//            // 输出文件
//            while ((length = inputStream.read(buf)) > 0) {
//                outputStream.write(buf, 0, length);
//                percentage = percentage + (length * 1.0) / total;
//            }
//            inputStream.close();
//        } catch (Exception e) {
//            log.error("download file", e);
//        }
//    }
//
////    @Operation(summary = "加密测试")
////    @PostMapping("/decryptPassword")
////    public Result<?> decryptPassword(@RequestBody LoginRequest loginBody) {
////        loginBody.setPassword("$2a$20$vkUzaZ4FXDAUIJkXIgmtAOrWxHZLFEAVtSo2TgDK3EMvTPVef2/i");
////        return Result.success(PasswordUtils.decryptPassword(loginBody.getPassword()));
////    }
//
//
//
//
//
//}
