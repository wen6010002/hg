package cn.szhg.admin.domain.entity;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 
 * @TableName sys_user_model_custom
 */
@EqualsAndHashCode(callSuper = true)
@TableName(value ="sys_user_model_custom")
@Data
public class SysUserModelCustom extends BaseEntity implements Serializable {

    /**
     * 
     */
    @TableField(value = "user_id")
    private String userId;

    /**
     * 当前审批对象ID
     */
    @TableField(value = "model_id")
    private String modelId;

    /**
     * 
     */
    @TableField(value = "customs_list")
    private String customsList;

    /**
     * 
     */
    @TableField(value = "status")
    private String status;

    /**
     * 
     */
    @TableField(value = "customs_code")
    private String customsCode;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}