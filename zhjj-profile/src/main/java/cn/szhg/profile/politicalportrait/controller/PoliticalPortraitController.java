package cn.szhg.profile.politicalportrait.controller;

import cn.szhg.profile.politicalportrait.domain.entity.politicalportrait.TimeCondition;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.profile.politicalportrait.domain.entity.politicalportrait.CollectionFile;
import cn.szhg.profile.politicalportrait.service.PoliticalPortraitService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 政治生态画像
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/politicalPortrait")
public class PoliticalPortraitController {

    private final PoliticalPortraitService politicalPortraitService;

    /**
     * 政治生态画像-执纪审查情况
     *
     * @param unitName 单位名称
     */
    @GetMapping("/review")
    public ResponseEntity<?> getReview(String unitName) {
        return ResponseEntity.ok(politicalPortraitService.getReview(unitName));
    }
    /**
     * 政治生态画像-会议材料
     *
     * @param customName 部门名称
     * @param timeCondition 时间范围
     */
    @GetMapping("/countFiles")
    public ResponseEntity<?> queryCountFiles(String customName, @Valid TimeCondition timeCondition) {
        return ResponseEntity.ok(politicalPortraitService.countFiles(customName, timeCondition));
    }


    /**
     * 政治生态画像-工作总结、巡查报告、审计报告
     * 查询文件列表
     */
    @GetMapping("/listFiles")
    public ResponseEntity<?> queryListFiles(CollectionFile request) {
        return ResponseEntity.ok(politicalPortraitService.listFiles(request));
    }

    /**
     * 政治生态画像-工作总结、巡查报告、审计报告
     * 下载doc文件
     */
    @GetMapping("/downloadDocFile")
    public void downloadDocFile(String id, HttpServletResponse response){
        politicalPortraitService.downloadDocFile(id, response);
    }



    /**
     * 政治生态画像-获取智慧大脑问题线索统计信息
     *
     * @param unitName 部门名称
     * @param timeCondition 时间范围
     */
    @GetMapping("/getAnalysisStatistic")
    public ResponseEntity<?> getAnalysisStatistic(String unitName, @Valid TimeCondition timeCondition) {
        return ResponseEntity.ok(politicalPortraitService.getAnalysisStatistic(unitName, timeCondition));
    }

    /**
     * 政治生态画像-获取关区疑似问题
     *
     * @param unitName 部门名称
     * @param timeCondition 时间范围
     */
    @GetMapping("/getCustomClueList")
    public ResponseEntity<?> getCustomClueList(String unitName, @Valid TimeCondition timeCondition) {
        return ResponseEntity.ok(politicalPortraitService.getCustomClueList(unitName, timeCondition));
    }

}
