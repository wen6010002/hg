package cn.szhg.smartbrain.modeling.vo;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
@Data
public class CustomsCodeVo {
    /** 关区名称*/
    @TableField(value = "data_role_name")
    private String dataRoleName;

    /** 模型名称*/
    @TableField(value = "data_role_code")
    private String dataRoleCode;
}