package cn.szhg.smartbrain.modeling.entity;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("model_reference")
public class ModelReferenceEntity {

    /** 主键*/
    @TableField(value = "id")
    private String id;

    /** 指引标题*/
    @TableField(value = "title")
    private String title;

    /** 指引内容*/
    @TableField(value = "content")
    private String content;

    /** 序号*/
    @TableField(value = "sort")
    private String sort;

    /** 模型代码*/
    @TableField(value = "model_code")
    private String modelCode;
}