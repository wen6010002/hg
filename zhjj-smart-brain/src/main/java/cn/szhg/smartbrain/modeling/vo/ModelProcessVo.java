package cn.szhg.smartbrain.modeling.vo;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;


@Data
public class ModelProcessVo {

    /** 模型原理标题*/
    @TableField(value = "title")
    private String title;

    /** 模型原理内容*/
    @TableField(value = "content")
    private String content;

    /** 模型逻辑图地址*/
    @TableField(value = "rule_img")
    private String ruleImg;

}