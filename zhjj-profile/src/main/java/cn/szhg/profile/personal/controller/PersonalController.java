package cn.szhg.profile.personal.controller;

import cn.szhg.profile.personal.service.PersonalService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 数字画像
 *
 * @author jinwuang
 */
@RestController
@RequestMapping("/personal")
@RequiredArgsConstructor
public class PersonalController {

    private final PersonalService personalService;


    /**
     * 数字画像
     * 行政画像 + 入关时间
     *
     * @param code 关号
     */
    @GetMapping("/getBasicInfo")
    public Result<?> getBasicInfo(String code) {
        return Result.success(personalService.getBasicInfo(code));
    }

    /**
     * 数字画像-获取关系数量
     *
     * @param code 关号
     */
    @GetMapping("/getRelationNum")
    public Result<?> getRelationNum(String code) {
        return Result.success(personalService.getRelationNum(code));
    }

    /**
     * 数字画像-职务变动
     *
     * @param code 关号
     */
    @GetMapping("/getWorkUpdateInfo")
    public Result<?> getWorkUpdateInfo(String code) {
        return Result.success(personalService.getWorkUpdateInfo(code));
    }

    /**
     * 数字画像-考核情况
     *
     * @param code 关号
     */
    @GetMapping("/getAssessment")
    public Result<?> getAssessment(String code) {
        return Result.success(personalService.getAssessment(code));
    }

    /**
     * 数字画像-执纪监察情况
     *
     * @param code 关号
     */
    @GetMapping("/getIntegrity")
    public Result<?> getIntegrity(String code) {
        return Result.success(personalService.getIntegrity(code));
    }

    /**
     * 数字画像-信访举报详情
     */
    @GetMapping("/getPetitionInfo")
    public Result<?> getPetitionInfo(String code) {
        return Result.success(personalService.getPetitionInfo(code));
    }

    /**
     * 数字画像-问题线索详情
     */
    @GetMapping("/getClueInfo")
    public Result<?> getClueInfo(String code) {
        return Result.success(personalService.getClueInfo(code));
    }

    /**
     * 数字画像-党纪处分详情
     */
    @GetMapping("/listParty")
    public Result<?> listParty(String code) {
        return Result.success(personalService.listParty(code));
    }

    /**
     * 数字画像-政务处分详情
     */
    @GetMapping("/getTitleInfo")
    public Result<?> getTitleInfo(String code) {
        return Result.success(personalService.getTitleInfo(code));
    }

    /**
     * 数字画像-问责情况详情
     */
    @GetMapping("/getAskDutyInfo")
    public Result<?> getAskDutyInfo(String code) {
        return Result.success(personalService.getAskDutyInfo(code));
    }

    /**
     * 数字画像-问题线索摘要
     *
     * @param code 关号
     */
    @GetMapping("/getProblemMainData")
    public Result<?> getProblemMainData(String code) {
        return Result.success(personalService.getProblemMainData(code));
    }

    /**
     * 数字画像-党廉意见回复情况
     *
     * @param code 关号
     */
    @GetMapping("/getDflzData")
    public Result<?> getDflzData(String code) {
        return Result.success(personalService.getDflzData(code));
    }

    /**
     * 数字画像-诚信档案
     *
     * @param code 关号
     */
    @GetMapping("/getIntegrityInfo")
    public Result<?> getIntegrityInfo(String code) {
        return Result.success(personalService.getIntegrityInfo(code));
    }

    /**
     * 数字画像-获取党组织和派驻纪检组评价意见
     */
    @GetMapping("/organizationalOpinions")
    public Result<?> organizationalOpinions(String code) {
        return Result.success(personalService.organizationalOpinions(code));
    }

    /**
     * 数字画像-荣誉情况
     *
     * @param code 关号
     */
    @GetMapping("/getRewardInfo")
    public Result<?> getRewardInfo(String code) {
        return Result.success(personalService.getRewardInfo(code));
    }

    /**
     * 数字画像-个人信息
     */
    @GetMapping("/getPersonalInfo")
    public Result<?> getPersonalInfo(String code) {
        return Result.success(personalService.getPersonalInfo(code));
    }

    /**
     * 数字画像-个人履历
     */
    @GetMapping("/getPersonResume")
    public Result<?> getPersonResume(String code) {
        return Result.success(personalService.getResume(code));
    }

    /**
     * 数字画像-获取家庭情况
     */
    @GetMapping("/getFamilyMember")
    public Result<?> getFamilyMember(String code) {
        return Result.success(personalService.getFamilyMember(code));
    }

    /**
     * 数字画像-三述报告
     */
    @GetMapping("/getThreeReport")
    public Result<?> getThreeReport(String code) {
        return Result.success(personalService.getThreeReport(code));
    }

    /**
     * 数字画像-个人事项申报不符情况
     */
    @GetMapping("/personNotMatch")
    public Result<?> personNotMatch(String code) {
        return Result.success(personalService.personNotMatch(code));
    }

    /**
     * 数字画像-学历情况
     */
    @GetMapping("/getEducation")
    public Result<?> getEducation(String code) {
        return Result.success(personalService.getEducation(code));
    }

    /**
     * 数字画像-获取评分信息
     */
    @GetMapping("/getScore")
    public Result<?> getScore(String code) {
        return Result.success(personalService.getScore(code));
    }
}
