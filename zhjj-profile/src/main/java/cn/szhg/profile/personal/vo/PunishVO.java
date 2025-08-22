package cn.szhg.profile.personal.vo;

import lombok.Data;

@Data
public class PunishVO {
    /**
     * 类型
     */
    private String type;

    /**
     * 办理时间
     */
    private String handleTime;

    /**
     * 问题描述
     */
    private String problemDesc;

    /**
     * 处置方式
     */
    private String handleType;

    /**
     * 组织处理
     */
    private String handleDetail;

    /**
     * 结论
     */
    private String result;
}
