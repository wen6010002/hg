package cn.szhg.sync.domain.entity.old;

import cn.szhg.sync.domain.entity.sync.SyncDeptInfo;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 
 * @TableName sys_dept
 */
@TableName(value ="sys_dept")
@Data
public class SysDept implements Serializable {
    /**
     * 
     */
    @TableField(value = "id")
    private String id;

    /**
     * 部门名称
     */
    @TableField(value = "name")
    private String name;

    /**
     * 
     */
    @TableField(value = "parent_id")
    private String parentId;

    /**
     * 
     */
    @TableField(value = "parent_ids")
    private String parentIds;

    /**
     * 
     */
    @TableField(value = "pic_file")
    private String picFile;

    /**
     * 
     */
    @TableField(value = "alias")
    private String alias;

    /**
     * 
     */
    @TableField(value = "sort")
    private String sort;

    /**
     * 
     */
    @TableField(value = "dept_code")
    private String deptCode;

    /**
     * 
     */
    @TableField(value = "dept_type")
    private String deptType;

    /**
     * 
     */
    @TableField(value = "create_by")
    private String createBy;

    /**
     * 
     */
    @TableField(value = "create_date")
    private LocalDateTime createDate;

    /**
     * 
     */
    @TableField(value = "update_by")
    private String updateBy;

    /**
     * 
     */
    @TableField(value = "update_date")
    private LocalDateTime updateDate;

    /**
     * 
     */
    @TableField(value = "del_flag")
    private String delFlag;

    /**
     * 
     */
    @TableField(value = "remarks")
    private String remarks;

    /**
     * 
     */
    @TableField(value = "main_id")
    private String mainId;

    /**
     * 
     */
    @TableField(value = "main_name")
    private String mainName;

    /**
     * 
     */
    @TableField(value = "org_id")
    private String orgId;

    /**
     * 
     */
    @TableField(value = "org_name")
    private String orgName;

    /**
     * 
     */
    @TableField(value = "dept_all_path")
    private String deptAllPath;

    /**
     * 
     */
    @TableField(value = "version")
    private Integer version;

    /**
     * 
     */
    @TableField(value = "status")
    private Integer status;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    public static SysDept of(SyncDeptInfo syncDeptInfo) {
        SysDept sysDept = new SysDept();
        sysDept.setId(syncDeptInfo.getId());
        sysDept.setName(syncDeptInfo.getName());
        sysDept.setParentId(syncDeptInfo.getParentId());
        sysDept.setSort(syncDeptInfo.getSort());
        sysDept.setDeptType(syncDeptInfo.getDeptType());
        sysDept.setCreateBy(syncDeptInfo.getCreateBy());
        sysDept.setCreateDate(syncDeptInfo.getCreateTime());
        sysDept.setUpdateBy(syncDeptInfo.getUpdateBy());
        sysDept.setUpdateDate(syncDeptInfo.getUpdateTime());
        sysDept.setDelFlag(syncDeptInfo.getDelFlag());
        sysDept.setDeptAllPath(syncDeptInfo.getDeptAllPath());
        return sysDept;
    }
}