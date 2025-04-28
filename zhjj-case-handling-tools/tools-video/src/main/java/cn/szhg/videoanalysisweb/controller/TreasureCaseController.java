package cn.szhg.videoanalysisweb.controller;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.videoanalysisweb.domain.constant.VideoModuleConstant;
import cn.szhg.videoanalysisweb.domain.entity.TreasureVideoEntity;
import cn.szhg.videoanalysisweb.storage.UploadService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import cn.szhg.videoanalysisweb.domain.entity.TreasureCaseEntity;
import cn.szhg.videoanalysisweb.result.Result;
import cn.szhg.videoanalysisweb.service.TreasureCaseService;
import cn.szhg.videoanalysisweb.service.TreasureVideoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 视频浓缩系统-专案
 *
 * @author tduck
 * @since 2023-10-18 15:20:48
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/tduck-api/treasure/case")
@Slf4j
public class TreasureCaseController {

    private final TreasureCaseService treasureCaseService;

    private final TreasureVideoService treasureVideoService;

    private final UploadService uploadService;

    /**
     * 视频浓缩系统-新建专案并推理携带的视频  (需要caseId)
     */
    @PostMapping("/submitTask")
    public Result<Boolean> submitTaskNewCaseAndAnalysisVideo(@RequestBody TreasureCaseEntity treasureCase) throws Exception {

        //判断是否是win
        List<TreasureVideoEntity> fileList = treasureCase.getFileList().stream().map(treasureVideo -> {
            String filePath = treasureVideo.getFilePath();
            if (StringUtils.isNotBlank(filePath)) {
                treasureVideo.setFilePath(VideoModuleConstant.VIDEO_MODULE + '/' + FileUtil.getName(filePath));
            }
            return treasureVideo;
        }).toList();
        treasureCase.setFileList(fileList);


        // 存储基本信息
        String id = treasureCaseService.saveOrUpdateCaseInfo(treasureCase);
        // 注意放入队列和将数据插入到数据库中不能放在一个方法中不然可能会造成数据库数据不一致的问题
        if (StrUtil.isNotBlank(id)) {
            treasureVideoService.asyncAnalysisVideo(id);
        }
        return Result.success(Boolean.TRUE);
    }


    /**
     * 查询视频浓缩系统-专案列表
     */
    @GetMapping("/page")
    public Result<?> queryPage(Page<TreasureCaseEntity> page, TreasureCaseEntity treasureCase) {
        return Result.success(treasureCaseService.pageSelectCaseList(page, treasureCase));
    }


    /**
     * 删除视频浓缩系统-专案
     *
     * @param caseId 主键串
     */
    @GetMapping("/delete/{caseId}")
    public Result<Boolean> delete(@PathVariable("caseId") String caseId) {
        return Result.success(treasureCaseService.deleteCase(caseId));
    }


    /**
     * 返回解析视频的进度信息
     */
    @GetMapping("/info/{caseId}")
    public Result<TreasureCaseEntity> caseInfo(@PathVariable("caseId") String caseId) {
        return Result.success(treasureCaseService.getCaseInfo(caseId));
    }

    /**
     * 修改视频浓缩系统-专案
     */
    @PostMapping("/update")
    public Result<String> update(@RequestBody TreasureCaseEntity treasureCase) throws Exception {
        return Result.success(treasureCaseService.saveOrUpdateCaseInfo(treasureCase));
    }


}


