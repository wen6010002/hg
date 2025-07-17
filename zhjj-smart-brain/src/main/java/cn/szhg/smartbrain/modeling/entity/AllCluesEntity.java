package cn.szhg.smartbrain.modeling.entity;


import cn.hutool.core.lang.UUID;
import cn.szhg.mysql.entity.BaseEntity;
import cn.szhg.smartbrain.modeling.entity.constants.FieldConstants;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 电商模型实体
 */
@Data
@TableName("all_clue")
public class AllCluesEntity  extends BaseEntity {

    /** 线索id*/
    @TableField(value = "clue_id")
    private String clueId;

    /** 进出境标志*/
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 线索状态*/
    @TableField(value = "status")
    private Integer status;

    /** 主体类型*/
    @TableField(value = "entity_type")
    private String entityType;

    /** 主体名称*/
    @TableField(value = "entity_name")
    private String entityName;

    /** 关区代码*/
    @TableField(value = "custom_code")
    private String customCode;

    /**线索归属单位*/
    @TableField(value = "ascription")
    private String ascription;

    /** 线索开始时间*/
    @TableField(value = "start_time")
    private String startTime;

    /** 线索结束时间*/
    @TableField(value = "end_time")
    private String endTime;

    /** 模型代码*/
    @TableField(value = "model_code")
    private String modelCode;

    /** 处理备注*/
    @TableField(value = "remark")
    private String remark;



    public AllCluesEntity(String customCode,Integer active,String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        this.setId(UUID.randomUUID().toString().replace("-", ""));
        this.clueId = problemId;
        this.setCreateBy(handlePerson);
        this.setCreateTime(handleTime);
        this.modelCode = modelCode;
        this.remark = operateReason;
        this.status = active;
        this.customCode = customCode;
    }
    public AllCluesEntity() {}
}