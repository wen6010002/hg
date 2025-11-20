package cn.szhg.profile.controller.personal;

import cn.szhg.profile.domain.service.personal.PersonalService;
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
     * @return 个人基本信息
     */
    @GetMapping("/getBasicInfo")
    public Result<?> getBasicInfo(String code) {
        return Result.success(personalService.getBasicInfo(code));
    }

    /**
     * 数字画像-职务变动
     *
     * @param code 关号
     * @return 职务变动信息列表
     */
    @GetMapping("/getWorkUpdateInfo")
    public Result<?> getWorkUpdateInfo(String code) {
        return Result.success(personalService.getWorkUpdateInfo(code));
    }

    /**
     * 数字画像-考核情况
     *
     * @param code 关号
     * @return 考核情况列表
     */
    @GetMapping("/getAssessment")
    public Result<?> getAssessment(String code) {
        return Result.success(personalService.getAssessment(code));
    }


    /**
     * 数字画像-问题线索摘要
     *
     * @param code 关号
     * @return 问题线索信息列表
     */
    @GetMapping("/getProblemMainData")
    public Result<?> getProblemMainData(String code) {
        return Result.success(personalService.getProblemMainData(code));
    }

    /**
     * 数字画像-党廉意见回复情况
     *
     * @param code 关号
     * @return 党廉意见数据列表
     */
    @GetMapping("/getDflzData")
    public Result<?> getDflzData(String code) {
        return Result.success(personalService.getDflzData(code));
    }

    /**
     * 数字画像-诚信档案
     *
     * @param code 关号
     * @return 诚信档案信息列表
     */
    @GetMapping("/getIntegrityInfo")
    public Result<?> getIntegrityInfo(String code) {
        return Result.success(personalService.getIntegrityInfo(code));
    }

    /**
     * 数字画像-获取党组织和派驻纪检组评价意见
     *
     * @param code 关号
     * @return 组织意见列表
     */
    @GetMapping("/organizationalOpinions")
    public Result<?> organizationalOpinions(String code) {
        return Result.success(personalService.organizationalOpinions(code));
    }

    /**
     * 数字画像-荣誉情况
     *
     * @param code 关号
     * @return 荣誉情况列表
     */
    @GetMapping("/getRewardInfo")
    public Result<?> getRewardInfo(String code) {
        return Result.success(personalService.getRewardInfo(code));
    }

    /**
     * 数字画像-个人信息
     *
     * @param code 关号
     * @return 个人详细信息
     */
    @GetMapping("/getPersonalInfo")
    public Result<?> getPersonalInfo(String code) {
        return Result.success(personalService.getPersonalInfo(code));
    }

    /**
     * 数字画像-个人履历
     *
     * @param code 关号
     * @return 个人履历列表
     */
    @GetMapping("/getPersonResume")
    public Result<?> getPersonResume(String code) {
        return Result.success(personalService.getResume(code));
    }

    /**
     * 数字画像-获取家庭情况
     *
     * @param code 关号
     * @return 家庭成员信息列表
     */
    @GetMapping("/getFamilyMember")
    public Result<?> getFamilyMember(String code) {
        return Result.success(personalService.getFamilyMember(code));
    }

    /**
     * 数字画像-个人事项申报不符情况
     *
     * @param code 关号
     * @return 不符情况列表
     */
    @GetMapping("/personNotMatch")
    public Result<?> personNotMatch(String code) {
        return Result.success(personalService.personNotMatch(code));
    }

    /**
     * 数字画像-学历情况
     *
     * @param code 关号
     * @return 学历信息列表
     */
    @GetMapping("/getEducation")
    public Result<?> getEducation(String code) {
        return Result.success(personalService.getEducation(code));
    }

    /**
     * 数字画像-获取评分信息
     *
     * @param code 关号
     * @return 评分信息
     */
    @GetMapping("/getScore")
    public Result<?> getScore(String code) {
        return Result.success(personalService.getScore(code));
    }


    /**
     * 获取GPT信息
     *
     * @param code 关号
     * @return GPT信息
     */
    @GetMapping("/getGptInfo")
    public Result<String> getGptInfo(String code) {
        return Result.success(personalService.getAllGptInfo(code));
    }
}
