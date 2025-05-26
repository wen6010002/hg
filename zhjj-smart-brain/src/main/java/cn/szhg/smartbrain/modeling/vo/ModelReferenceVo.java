package cn.szhg.smartbrain.modeling.vo;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;


@Data
public class ModelReferenceVo {

    /** 指引标题*/
    @TableField(value = "title")
    private String title;

    /** 指引内容*/
    @TableField(value = "content")
    private String content;

}