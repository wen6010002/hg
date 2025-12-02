package cn.szhg.admin.domain.entity;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 角色表
 * @TableName sys_role
 */
@TableName(value ="sys_role")
@Data
public class SysRole extends BaseEntity implements Serializable {
    /**
     * 角色名称
     */
    @TableField(value = "name")
    private String name;

    /**
     * 角色编码
     */
    @TableField(value = "code")
    private String code;

    /**
     * 是否可用
     */
    @TableField(value = "usable")
    private Integer usable;

//    /**
//     * 是否系统角色
//     */
//    @TableField(value = "is_sys")
//    private Integer isSys;

    /**
     * 备注
     */
    @TableField(value = "remarks")
    private String remarks;

    /**
     * 角色类别
     */
    @TableField(value = "type")
    private String type;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
