package cn.szhg.smartbrain.modeling.entity;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.List;


@Data
@TableName("sys_menu")
public class SysMenusEntity extends BaseEntity {

    /** 模型名称*/
    @TableField(value = "name")
    private String name;

    /** 模型名称*/
    @TableField(value = "model_table_name",exist = false)
    private String modelTableName;


    /** 所属关区号 */
    @TableField(value = "customs_code",exist = false)
    private String customsCode;

    /** 父菜单id */
    @TableField(value = "parent_id")
    private String parentId;

    /** 模型code */
    @TableField(value = "id")
    private String code;

    /** 模型关系id */
    @TableField(value = "model_id")
    private String modelId;

    /** 子集菜单（若有） */
    @TableField(value = "menus",exist = false)
    private List<SysMenusEntity> menus;

    /** 模型未处理数量 */
    @TableField(value = "untreated_count",exist = false)
    private Integer untreatedCount;
}