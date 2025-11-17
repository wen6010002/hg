package cn.szhg.profile.controller.personal;

import cn.szhg.profile.domain.service.personal.PersonalService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 数字画像控制器
 * 提供关员数字画像综合信息查询接口，包括基本信息、职务变动、考核情况、
 * 问题线索、组织评价、荣誉奖励、家庭情况、学历信息、评分等功能
 *
 * @author jinwuang
 */
@RestController
@RequestMapping("/personal")
@RequiredArgsConstructor
public class PersonalController {

    private final PersonalService personalService;


    /**
     * 获取数字画像-个人基本信息
     * 查询关员的行政画像和入关时间等基本信息
     *
     * @param code 关员编号/关号
     * @return 个人基本信息数据
     */
    @GetMapping("/getBasicInfo")
    public Result<?> getBasicInfo(String code) {
        return Result.success(personalService.getBasicInfo(code));
    }

    /**
     * 获取数字画像-职务变动
     * 查询关员历任职务变动信息
     *
     * @param code 关员编号/关号
     * @return 职务变动信息列表
     */
    @GetMapping("/getWorkUpdateInfo")
    public Result<?> getWorkUpdateInfo(String code) {
        return Result.success(personalService.getWorkUpdateInfo(code));
    }

    /**
     * 获取数字画像-考核情况
     * 查询关员年度考核情况信息
     *
     * @param code 关员编号/关号
     * @return 考核情况列表
     */
    @GetMapping("/getAssessment")
    public Result<?> getAssessment(String code) {
        return Result.success(personalService.getAssessment(code));
    }


    /**
     * 获取数字画像-问题线索摘要
     * 查询与关员相关的问题线索摘要信息
     *
     * @param code 关员编号/关号
     * @return 问题线索信息列表
     */
    @GetMapping("/getProblemMainData")
    public Result<?> getProblemMainData(String code) {
        return Result.success(personalService.getProblemMainData(code));
    }

    /**
     * 获取数字画像-党廉意见回复情况
     * 查询关员党廉征询回复的意见情况
     *
     * @param code 关员编号/关号
     * @return 党廉意见数据列表
     */
    @GetMapping("/getDflzData")
    public Result<?> getDflzData(String code) {
        return Result.success(personalService.getDflzData(code));
    }

    /**
     * 获取数字画像-诚信档案
     * 查询关员的诚信档案信息
     *
     * @param code 关员编号/关号
     * @return 诚信档案信息列表
     */
    @GetMapping("/getIntegrityInfo")
    public Result<?> getIntegrityInfo(String code) {
        return Result.success(personalService.getIntegrityInfo(code));
    }

    /**
     * 获取数字画像-组织评价意见
     * 查询党组织和派驻纪检组对关员的评价意见
     *
     * @param code 关员编号/关号
     * @return 组织评价意见列表
     */
    @GetMapping("/organizationalOpinions")
    public Result<?> organizationalOpinions(String code) {
        return Result.success(personalService.organizationalOpinions(code));
    }

    /**
     * 获取数字画像-荣誉情况
     * 查询关员所获得的荣誉奖励情况
     *
     * @param code 关员编号/关号
     * @return 荣誉情况列表
     */
    @GetMapping("/getRewardInfo")
    public Result<?> getRewardInfo(String code) {
        return Result.success(personalService.getRewardInfo(code));
    }

    /**
     * 获取数字画像-个人详细信息
     * 查询关员的个人详细档案信息
     *
     * @param code 关员编号/关号
     * @return 个人详细信息数据
     */
    @GetMapping("/getPersonalInfo")
    public Result<?> getPersonalInfo(String code) {
        return Result.success(personalService.getPersonalInfo(code));
    }

    /**
     * 获取数字画像-个人履历
     * 查询关员的完整工作履历记录
     *
     * @param code 关员编号/关号
     * @return 个人履历列表
     */
    @GetMapping("/getPersonResume")
    public Result<?> getPersonResume(String code) {
        return Result.success(personalService.getResume(code));
    }

    /**
     * 获取数字画像-家庭情况
     * 查询关员的家庭成员信息
     *
     * @param code 关员编号/关号
     * @return 家庭成员信息列表
     */
    @GetMapping("/getFamilyMember")
    public Result<?> getFamilyMember(String code) {
        return Result.success(personalService.getFamilyMember(code));
    }

    /**
     * 获取数字画像-个人事项申报不符情况
     * 查询关员个人事项申报中的不符情况
     *
     * @param code 关员编号/关号
     * @return 不符情况列表
     */
    @GetMapping("/personNotMatch")
    public Result<?> personNotMatch(String code) {
        return Result.success(personalService.personNotMatch(code));
    }

    /**
     * 获取数字画像-学历情况
     * 查询关员的学历信息
     *
     * @param code 关员编号/关号
     * @return 学历信息列表
     */
    @GetMapping("/getEducation")
    public Result<?> getEducation(String code) {
        return Result.success(personalService.getEducation(code));
    }

    /**
     * 获取数字画像-评分信息
     * 查询关员的综合评分信息
     *
     * @param code 关员编号/关号
     * @return 评分信息数据
     */
    @GetMapping("/getScore")
    public Result<?> getScore(String code) {
        return Result.success(personalService.getScore(code));
    }


    /**
     * 获取数字画像-GPT分析信息
     * 查询关员的GPT分析总结信息
     *
     * @param code 关员编号/关号
     * @return GPT分析信息字符串
     */
    @GetMapping("/getGptInfo")
    public Result<String> getGptInfo(String code) {
        return Result.success(personalService.getAllGptInfo(code));
    }
}
