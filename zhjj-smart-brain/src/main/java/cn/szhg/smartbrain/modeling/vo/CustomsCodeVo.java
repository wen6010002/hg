package cn.szhg.smartbrain.modeling.vo;

import com.baomidou.mybatisplus.annotation.TableField;

import lombok.Data;

import java.io.Serializable;

/**
 * 关区信息
 */
@Data
public class CustomsCodeVo implements Serializable {
    /** 关区名称*/
    @TableField(value = "data_role_name")
    private String dataRoleName;

    /** 模型名称*/
    @TableField(value = "data_role_code")
    private String dataRoleCode;
}