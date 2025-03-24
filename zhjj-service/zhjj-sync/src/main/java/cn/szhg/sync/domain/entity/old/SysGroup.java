package cn.szhg.sync.domain.entity.old;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 
 * @TableName sys_group
 */
@TableName(value ="sys_group")
@Data
public class SysGroup implements Serializable {
    /**
     * 
     */
    @TableField(value = "id")
    private String id;

    /**
     * 
     */
    @TableField(value = "group_name")
    private String groupName;

    /**
     * 
     */
    @TableField(value = "parent_id")
    private String parentId;

    /**
     * 
     */
    @TableField(value = "group_path")
    private String groupPath;

    /**
     * 
     */
    @TableField(value = "group_sort")
    private String groupSort;

    /**
     * 
     */
    @TableField(value = "pre_group_id")
    private String preGroupId;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}