package cn.szhg.smartbrain.modeling.vo;


import com.baomidou.mybatisplus.annotation.TableField;

import lombok.Data;

import java.io.Serializable;

/**
 * 模型指引回参
 */
@Data
public class ModelReferenceVo implements Serializable {

    /** 指引标题*/
    @TableField(value = "title")
    private String title;

    /** 指引内容*/
    @TableField(value = "content")
    private String content;

}