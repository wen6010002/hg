package cn.szhg.admin.domain.entity;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 *
 * @TableName sys_dept mybatis-plus 实体类
 */
@TableName(value ="sys_dept")
@Data
public class SysDept extends BaseEntity implements Serializable {
    /**
     * 部门三统一id
     */
    @TableField(value = "dept_santongyi_id")
    private String deptSantongyiId;

    /**
     *
     */
    @TableField(value = "name")
    private String name;

    /**
     *
     */
    @TableField(value = "parent_santongyi_id")
    private String parentSantongyiId;

    /**
     *
     */
    @TableField(value = "parent_id")
    private String parentId;

    /**
     *
     */
    @TableField(value = "sort")
    private Integer sort;

    /**
     * 部门类别, 0 隶属关   1职能部门
     */
    @TableField(value = "dept_type")
    private String deptType;

    /**
     *
     */
    @TableField(value = "dept_all_path")
    private String deptAllPath;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
