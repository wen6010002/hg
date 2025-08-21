package cn.szhg.oa.controller;


import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 文件上传下载控制器
 * @author lichong
 * @since 2025-08-20
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/minio")
public class MinioController {

    /**
     * todo 上传文件到minio
     * @param keyWord 关键字
     * @return 删除结果
     */
    @GetMapping("/upload")
    public Result<?> uploadFile(@PathVariable String keyWord) {
        return Result.success(null);
    }


    /**
     * todo 从minio下载文件
     * @param keyWord 关键字
     * @return 删除结果
     */
    @GetMapping("/download")
    public Result<?> downloadFile(@PathVariable String keyWord) {
        return Result.success(null);
    }


    /**
     * todo 删除文件
     * @param keyWord 关键字
     * @return 删除结果
     */
    @GetMapping("/delete")
    public Result<?> deleteFile(@PathVariable String keyWord) {
        return Result.success(null);
    }
}
