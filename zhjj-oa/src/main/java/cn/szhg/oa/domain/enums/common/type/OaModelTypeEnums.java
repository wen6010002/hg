package cn.szhg.oa.domain.enums.common.type;

import lombok.Getter;

@Getter
public enum OaModelTypeEnums {

    /*
      1：智慧巡察 zhxc
     */
//    ZHXC("智慧巡察", "zhxc"),
//    ZHXC("智慧巡察", "zhxc"),


    /**
     * 党廉模块
     */
    DFLJ("dflj","党风廉政意见申请"),

    /**
     * 巡察整改-反馈会议
     */
    FEEDBACK_MEETING("xsxc_feedback_meeting", "反馈会议"),
    /**
     * 巡察整改-整改方案
     */
    RECTIFICATION("xsxc-rectification", "整改方案"),
    /**
     * 巡察整改-中长期整改
     */
    PERMANENTLY("xsxc-permanently","中长期整改"),
    /**
     * 巡察整改-民主生活会材料
     */
    DEMOCRATIC_LIFE("xsxc-democraticLife", "民主生活会材料"),
    /**
     * 集中整改报告
     */
    CENTRALIZED_PROCESS("xsxc-centralizedProgress", "集中整改报告"),
    /**
     * 巡察整改-整改落实反馈
     */
    SUPERVISE_CHILD("xsxc-superviseChild", "整改落实反馈"),
    /**
     * 巡察整改-整改检查记录
     */
    SUPERVISE_LOG("xsxc-superviseLog", "整改检查记录"),


    /**
     * 监督工作-监督工作要点
     */
    JDGZYD("jdgz-keyPoint", "监督工作要点"),
    /**
     * 监督工作-年度计划
     */
    ANNEL_PLAN("jdgz-annualPlan", "年度计划"),
    /**
     * 监督工作-工作提示
     */
    WORK_PROMPT("jdgz-workPrompt", "工作提示"),

    /**
     * 监督工作-专项监督
     */
    ZXJD("jdgz-zxjd", "专项监督"),
    /**
     * 监督工作-专项监督办理
     */
    ZXJD_DETAIL("jdgz-zxjd-detail", "专项监督办理"),
    /**
     * 监督工作-日常监督
     */
    RCJD("jdgz-rcjd", "日常监督"),
    /**
     * 监督工作-政治监督
     */
    ZZJD("jdgz-zzjd", "政治监督");

    /**
     * 类型代码
     */
    private final String code;
    /**
     * 类型标签
     */
    private final String modelName;



    OaModelTypeEnums(String code, String modelName) {
        this.code = code;
        this.modelName = modelName;
    }

    /**
     * 根据 code 获取对应的枚举实例
     */
    public static OaModelTypeEnums getByCode(String code) {
        if (code == null || code.isEmpty()) {
            return null; // 如果 code 为空，直接返回 null
        }
        for (OaModelTypeEnums type : OaModelTypeEnums.values()) {
            if (type.code.equals(code)) {
                return type; // 找到匹配的枚举实例
            }
        }
        return null; // 如果没有匹配的，返回 null
    }
}
