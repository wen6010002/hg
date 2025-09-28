package cn.szhg.api.smartbrain.response.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 问题模型结果信息
 */
@Data
public class AllClueInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * 科室
     */
    private String dept;

    /**
     * 疑似问题业务主体
     */
    private String entityName;

    /**
     * 问题模型（SQL中：concat('模型-', model_info.model_name)）
     */
    private String problemModel;

    /**
     * 问题时间（对应 start_time）
     */
    private String problemTime;

    /**
     * 线索号
     */
    private String clueId;

    /**
     * 进出口
     */
    private String ieFlag;

    /**
     * 问题主体类型
     */
    private String entityType;

    /**
     * 模型代码
     */
    private String modelCode;
}