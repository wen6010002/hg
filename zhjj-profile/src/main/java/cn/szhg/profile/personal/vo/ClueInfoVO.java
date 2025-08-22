package cn.szhg.profile.personal.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * XfProblem
 */
@Data
public class ClueInfoVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 办理时间
     */
    private String data;
    /**
     * 类型（信访、线索、初核、立案）等
     */
    private String origin;
    /**
     * 问题描述
     */
    private String mainProblem;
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

    /**
     * 处置时间
     */
    private String handleTime;
}
