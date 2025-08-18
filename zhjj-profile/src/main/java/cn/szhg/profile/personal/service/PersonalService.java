package cn.szhg.profile.personal.service;

import cn.szhg.profile.personal.vo.*;

import java.util.List;

/**
 * 数字画像-服务接口
 *
 * @author jinwuang
 */
public interface PersonalService {

    /**
     * 数字画像
     * 行政画像 + 入关时间
     *
     * @param code 关号
     */
    PersonBasicInfoVO getBasicInfo(String code);

    /**
     * 数字画像-获取关系数量
     *
     * @param code 关号
     */
    RelationNumVO getRelationNum(String code);


    /**
     * 数字画像-职务变动
     *
     * @param code 关号
     */
    List<WorkUpdateVO> getWorkUpdateInfo(String code);

    /**
     * 数字画像-考核情况
     *
     * @param code 关号
     */
    List<AssessmentVO> getAssessment(String code);

    /**
     * 数字画像-执纪监察情况
     *
     * @param code 关号
     */
    IntegrityNumVO getIntegrity(String code);

//    /**
//     * 数字画像-问题线索摘要
//     *
//     * @param code 关号
//     */
//    List<ProblemMainData> getProblemMainData(String code);
//
//    /**
//     * 数字画像-党廉意见回复情况
//     *
//     * @param code 关号
//     */
//    List<BusDfljTable> getReply(String code);

    /**
     * 数字画像-诚信档案
     *
     * @param code 关号
     */
    List<IntegrityInfoVO> getIntegrityInfo(String code);

    /**
     * 数字画像-荣誉情况
     *
     * @param code 关号
     */
    List<RewardInfoVO> getRewardInfo(String code);
}
