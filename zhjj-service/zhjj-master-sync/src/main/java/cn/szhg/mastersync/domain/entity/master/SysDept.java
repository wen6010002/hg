package cn.szhg.mastersync.domain.entity.master;

import cn.szhg.mastersync.domain.entity.sync.SyncDeptInfo;
import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

/**
 * 
 * @TableName sys_dept
 */
@TableName(value ="sys_dept")
@Data
public class SysDept extends BaseEntity {
    /**
     * 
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

    /**
     * 部门在三统一的id
     */
    @TableField(value = "dept_santongyi_id")
    private String deptSantongyiId;

    /**
     * 部门在的父部门在三统一的id
     */
    @TableField(value = "parent_santongyi_id")
    private String parentSantongyiId;
    public static SysDept of(SyncDeptInfo syncDeptInfo){
        SysDept sysDept = new SysDept();
        sysDept.setDeptSantongyiId(syncDeptInfo.getDeptSantongyiId());
        sysDept.setName(syncDeptInfo.getName());
        sysDept.setParentSantongyiId(syncDeptInfo.getParentSantongyiId());
        if(StringUtils.isNumeric(syncDeptInfo.getSort())) {
            sysDept.setSort(Integer.parseInt(syncDeptInfo.getSort()));
        }
        sysDept.setDeptType(syncDeptInfo.getDeptType());
        sysDept.setDeptAllPath(syncDeptInfo.getDeptAllPath());
        sysDept.setCreateBy(syncDeptInfo.getCreateBy());
        sysDept.setCreateTime(syncDeptInfo.getCreateTime());
        sysDept.setUpdateBy(syncDeptInfo.getUpdateBy());
        sysDept.setUpdateTime(syncDeptInfo.getUpdateTime());
        sysDept.setDelFlag(syncDeptInfo.getDelFlag());
        return sysDept;
    }
}