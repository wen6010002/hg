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
 * 提供政治生态画像综合信息查询接口，包括执纪审查、问题线索统计、会议材料、
 * 文件管理、四种形态等功能
 *
 * @author jinwuang
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/politicalPortrait")
public class PoliticalPortraitController {

    private final PoliticalPortraitService politicalPortraitService;

    /**
     * 获取政治生态画像-执纪审查情况
     * 查询指定单位的执纪审查情况统计信息
     *
     * @param customCode 单位编码/单位名称
     * @return 执纪审查情况数据
     */
    @GetMapping("/review")
    public Result<?> getReview(String customCode) {
        return Result.success(politicalPortraitService.getReview(customCode));
    }

    /**
     * 获取政治生态画像-问题线索统计分析
     * 查询指定单位的智慧大脑问题线索统计分析信息
     *
     * @param customCode 单位编码/单位名称
     * @param timeCondition 时间条件（开始日期、结束日期等）
     * @return 问题线索统计分析信息数据
     */
    @GetMapping("/getAnalysisStatistic")
    public Result<?> getAnalysisStatistic(String customCode, @Valid TimeCondition timeCondition) {
        return Result.success(politicalPortraitService.getAnalysisStatistic(customCode, timeCondition));
    }

    /**
     * 获取政治生态画像-关区疑似问题列表
     * 查询指定单位的关区疑似问题列表数据
     *
     * @param customCode 单位编码/单位名称
     * @param timeCondition 时间条件（开始日期、结束日期等）
     * @return 关区疑似问题列表数据
     */
    @GetMapping("/getCustomClueList")
    public Result<?> getCustomClueList(String customCode, @Valid TimeCondition timeCondition) {
        return Result.success(politicalPortraitService.getCustomClueList(customCode, timeCondition));
    }

    /**
     * 获取政治生态画像-会议材料统计
     * 统计指定单位的会议材料数量
     *
     * @param customCode 单位编码/单位名称
     * @param timeCondition 时间条件（开始日期、结束日期等）
     * @return 会议材料统计数据
     */
    @GetMapping("/countFiles")
    public Result<?> queryCountFiles(String customCode, @Valid TimeCondition timeCondition) {
        return Result.success(politicalPortraitService.countFiles(customCode, timeCondition));
    }


    /**
     * 获取政治生态画像-文件列表
     * 查询工作总结、巡查报告、审计报告等文件列表
     *
     * @param request 查询条件请求对象
     * @return 文件列表数据
     */
    @GetMapping("/listFiles")
    public Result<?> queryListFiles(CollectionFileVO request) {
        return Result.success(politicalPortraitService.listFiles(request));
    }

    /**
     * 获取政治生态画像-四种形态统计
     * 查询指定单位的四种形态（纯一、已函询、初核、立案）的数量统计
     *
     * @param customCode 单位编码/单位名称
     * @return 四种形态数量统计数据
     */
    @GetMapping("/fourForm/getCount")
    public Result<?> getCount(String customCode) {
        return Result.success(politicalPortraitService.getCount(customCode));
    }

    /**
     * 获取政治生态画像-四种形态详情列表
     * 查询指定单位特定形态的详情信息列表
     *
     * @param customCode 单位编码/单位名称
     * @param status 形态状态编码
     * @return 指定形态的详情列表数据
     */
    @GetMapping("/fourForm/getFourFormInfo")
    public Result<?> getFourFormInfo(String customCode, String status) {
        return Result.success(politicalPortraitService.getFourFormInfo(customCode, status));
    }

}
