package cn.szhg.smartbrain.modeling.entity;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 关区实体
 */
@Data
@TableName("customs_code")
public class CustomsCodeEntity extends BaseEntity {

    /** 关区名称*/
    @TableField(value = "data_role_name")
    private String dataRoleName;

    /** 模型名称*/
    @TableField(value = "data_role_code")
    private String dataRoleCode;
}