package cn.szhg.oa.domain.entity.jdgz;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.List;


/**
 * 监督工作要点主表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "sup_label")
public class JdgzydLabel extends BaseEntity implements Serializable {

    /**
     * 标签名称
     */
    @TableField(value = "name")
    private String name;

    /**
     * 标签描述
     */
    @TableField(value = "description")
    private String description;

    /**
     * 标签类型 0为一级标签 1为二级标签
     */
    @TableField(value = "type")
    private String type;

    /**
     * 模型类型 0为年度计划 1为监督要点 2为工作提示
     */
    @TableField(value = "model_type")
    private String modelType;

    /**
     * 主表状态
     */
    @TableField(value = "status")
    private int status;

    /**
     * 父编号id
     */
    @TableField(value = "parent_id")
    private String parentId;

    /**
     * 排序
     */
    @TableField(value = "sort")
    private Integer sort;

    /**
     * 创建人部门名称
     */
    @TableField(value = "dept_name")
    private String deptName;

    /**
     * 创建人名称
     */
    @TableField(value = "create_name")
    private String createName;

    /**
     *  二级标签名称
     */
    @TableField(exist = false)
    private List<String> secondNames;

    /**
     * 二级标签描述
     */
    @TableField(exist = false)
    private List<String> secondDescription;
}
