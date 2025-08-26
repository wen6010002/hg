package cn.szhg.api.oa.response.data;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;

@Data
public class XfProblemDTO implements Serializable {

    /**
     * 类型（信访、线索、初核、立案）等
     */
    @TableField(value = "problem_type")
    private String problemType;
    /**
     * 办理时间
     */
    @TableField(value = "hand_time")
    private String handTime;
    /**
     * 问题描述
     */
    @TableField(value = "problem_desc")
    private String problemDesc;
    /**
     * 处置方式
     */
    @TableField(value = "hand_type")
    private String handType;
    /**
     * 组织处理
     */
    @TableField(value = "hand_detail")
    private String handDetail;
    /**
     * 结论
     */
    @TableField(value = "result")
    private String result;
}
