package cn.szhg.oa.domain.enums.xczg;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 巡察整改-整改方案状态枚举
 */
@Getter
@AllArgsConstructor
public enum ExamineStatusEnums {

    /**
     * 创建中(保存)，值为 1 （创建记录  没有审批记录）
     */
    EXAMINE_CREATING(1, "创建中(保存)"),
    /**
     * 科长待审批，值为 2
     */
    EXAMINE_DIVISION_LEADER_TODO_APPROVE(2, "科长待审批"),
    /**
     * 关领导待审批，值为 3
     */
    EXAMINE_UNIT_LEADER_TODO_APPROVE(3, "关领导待审批"),
    /**
     * 监督部门科员待审批，值为 4
     */
    EXAMINE_SUPERVISE_DEPT_TODO_APPROVE(4, "监督部门科员待审批"),
    /**
     * 完成，值为 5
     */
    EXAMINE_FINISH(5, "完成"),
    /**
     * 退回待修改 ，值为 6
     */
    EXAMINE_UPDATE(6, "退回待修改"),
    /**
     * 皇岗海关 特殊处长审批，值为 9
     */
    EXAMINE_HUNANGGANG_CHUZHANG(9, "皇岗海关处长审批"),
    /**
     * 监督台账发布 待科长审批，值为 10
     */
    SUPERVISE_GENERATION(10, "监督台账发布待科长审批"),
    /**
     * 生成前科长待审批，值为 22
     */
    EXAMINE_DIVISION_LEADER_TODO_APPROVE_BEFORE_GENERATE(22, "生成前科长待审批");


    private final Integer code;

    private final String desc;

    /**
     * 根据code获取枚举
     */
    public static ExamineStatusEnums fromCode(int code) {
        for (ExamineStatusEnums value : values()) {
            if (value.code == code) {
                return value;
            }
        }
        return null;
    }

    /**
     * 部门名称常量
     */
    public static final String JJJCYK = "纪检监察一科";

}
