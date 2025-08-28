package cn.szhg.smartbrain.modeling.entity;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 系统菜单实体
 */
@Data
@TableName("sys_menu")
public class SysMenusEntity extends BaseEntity {

    /** 模型名称*/
    @TableField(value = "name")
    private String name;


    /** 父菜单id */
    @TableField(value = "parent_id")
    private String parentId;

    /** 模型code */
    @TableField(value = "id")
    private String code;

    /** 模型关系id */
    @TableField(value = "model_id")
    private String modelId;
}