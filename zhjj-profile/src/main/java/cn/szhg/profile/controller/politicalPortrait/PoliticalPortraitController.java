package cn.szhg.profile.controller.politicalPortrait;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.profile.domain.service.politicalPortrait.PoliticalPortraitService;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CollectionFileVO;
import cn.szhg.web.vo.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 政治生态画像控制器
 *
 * @author jinwuang
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/politicalPortrait")
public class PoliticalPortraitController {

    private final PoliticalPortraitService politicalPortraitService;

    /**
     * 政治生态画像-执纪审查情况
     *
     * @param customCode 单位名称
     * @return 执纪审查情况数据
     */
    @GetMapping("/review")
    public Result<?> getReview(String customCode) {
        return Result.success(politicalPortraitService.getReview(customCode));
    }

    /**
     * 政治生态画像-获取智慧大脑问题线索统计信息
     *
     * @param customCode 部门名称
     * @param timeCondition 时间范围
     * @return 问题线索统计信息
     */
    @GetMapping("/getAnalysisStatistic")
    public Result<?> getAnalysisStatistic(String customCode, @Valid TimeCondition timeCondition) {
        return Result.success(politicalPortraitService.getAnalysisStatistic(customCode, timeCondition));
    }

    /**
     * 政治生态画像-获取关区疑似问题
     *
     * @param customCode 部门名称
     * @param timeCondition 时间范围
     * @return 关区疑似问题列表
     */
    @GetMapping("/getCustomClueList")
    public Result<?> getCustomClueList(String customCode, @Valid TimeCondition timeCondition) {
        return Result.success(politicalPortraitService.getCustomClueList(customCode, timeCondition));
    }

    /**
     * 政治生态画像-会议材料
     *
     * @param customCode 单位名称
     * @param timeCondition 时间范围
     * @return 会议材料统计数据
     */
    @GetMapping("/countFiles")
    public Result<?> queryCountFiles(String customCode, @Valid TimeCondition timeCondition) {
        return Result.success(politicalPortraitService.countFiles(customCode, timeCondition));
    }


    /**
     * 政治生态画像-工作总结、巡查报告、审计报告
     * 查询文件列表
     *
     * @param request 查询条件
     * @return 文件列表数据
     */
    @GetMapping("/listFiles")
    public Result<?> queryListFiles(CollectionFileVO request) {
        return Result.success(politicalPortraitService.listFiles(request));
    }

    /**
     * 政治生态画像-四种形态
     * 各形态数量
     *
     * @param customCode 单位名称
     * @return 四种形态数量统计
     */
    @GetMapping("/fourForm/getCount")
    public Result<?> getCount(String customCode) {
        return Result.success(politicalPortraitService.getCount(customCode));
    }

    /**
     * 政治生态画像-四种形态
     * 获取某种形态列表
     *
     * @param customCode 单位名称
     * @return 某种形态信息列表
     */
    @GetMapping("/fourForm/getFourFormInfo")
    public Result<?> getFourFormInfo(String customCode, String status) {
        return Result.success(politicalPortraitService.getFourFormInfo(customCode, status));
    }

}
