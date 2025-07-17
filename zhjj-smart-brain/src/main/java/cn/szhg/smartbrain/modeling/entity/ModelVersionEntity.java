package cn.szhg.smartbrain.modeling.entity;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 模型版本实体
 */
@Data
@TableName("model_update_info")
public class ModelVersionEntity implements Serializable {

    /** 创建时间*/
    @TableField(value = "create_time")
    private LocalDateTime createTime;

    /** 版本次*/
    @TableField(value = "version_title")
    private String versionTitle;

    /** 版本内容*/
    @TableField(value = "content")
    private String content;

    /** 模型代码*/
    @TableField(value = "model_code")
    private String modelCode;
}