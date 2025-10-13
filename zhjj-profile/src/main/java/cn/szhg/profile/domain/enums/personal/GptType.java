package cn.szhg.profile.domain.enums.personal;

import lombok.Getter;

/**
 * GPT类型
 *
 * @author jin
 */
@Getter
public enum GptType {
    BASE_INFO("baseInfo", "基本信息和学历介绍"),
    FAMILY_INFO("familyInfo", "家庭成员和关内关系介绍"),
    PUNISHMENT_INFO("punishmentInfo", "惩戒信息"),
    BUSINESS_INFO("businessInfo", "行权信息"),
    REWARD_INFO("rewardInfo", "奖励信息"),
    WORK_INFO("workInfo", "职务变动信息"),
    EXAMINE_INFO("examineInfo", "考核信息");

    private final String code;
    private final String desc;

    GptType(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

}
