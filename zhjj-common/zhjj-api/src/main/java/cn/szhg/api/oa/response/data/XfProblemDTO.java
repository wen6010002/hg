package cn.szhg.api.oa.response.data;

import lombok.Data;

import java.io.Serializable;

@Data
public class XfProblemDTO implements Serializable {

    /**
     * 类型（信访、线索、初核、立案）等
     */

    private String problemType;
    /**
     * 办理时间
     */

    private String handTime;
    /**
     * 问题描述
     */

    private String problemDesc;
    /**
     * 处置方式
     */

    private String handType;
    /**
     * 组织处理
     */

    private String handDetail;
    /**
     * 结论
     */

    private String result;
}
