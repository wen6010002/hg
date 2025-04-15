package cn.szhg.mastersync.domain.entity.master;

import cn.szhg.mastersync.domain.entity.sync.SyncApprovalInfo;
import cn.szhg.mastersync.domain.entity.sync.SyncUserDeptInfo;
import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 用户-部门表
 * @TableName sys_user_dept
 */
@TableName(value ="sys_user_dept")
@Data
public class SysUserDept extends BaseEntity {
    /**
     * 用户主键
     */
    @TableField(value = "user_id")
    private String userId;

    /**
     * 部门主键
     */
    @TableField(value = "dept_id")
    private String deptId;

    /**
     * 用户在三统一的id
     */
    @TableField(value = "user_santongyi_id")
    private String userSantongyiId;

    /**
     * 部门在三统一的id
     */
    @TableField(value = "dept_santongyi_id")
    private String deptSantongyiId;

    /**
     * 用户在部门对应的排序值
     */
    @TableField(value = "user_sort")
    private Integer userSort;

    /**
     * 0: 该用户属于隶属关   1： 该用户属于职能单位
     */
    @TableField(value = "user_flag")
    private String userFlag;

    /**
     * 用户的职级
     */
    @TableField(value = "user_rank_name")
    private String userRankName;

    public static SysUserDept of(SyncUserDeptInfo syncUserDeptInfo){
        SysUserDept sysUserDept = new SysUserDept();
        sysUserDept.setUserSantongyiId(syncUserDeptInfo.getUserId());
        sysUserDept.setDeptSantongyiId(syncUserDeptInfo.getDeptId());
        sysUserDept.setUserSort(Integer.parseInt(syncUserDeptInfo.getUserSort()));
        if (syncUserDeptInfo.getUserSort() != null) {
            sysUserDept.setUserSort((Integer.parseInt(syncUserDeptInfo.getUserSort())));
        }
        sysUserDept.setDeptSantongyiId(syncUserDeptInfo.getDeptId());
//        sysUserDept.setUserFlag(syncUserDeptInfo.getUserFlag());
        sysUserDept.setUserRankName(syncUserDeptInfo.getUserRankName());
        sysUserDept.setCreateBy(syncUserDeptInfo.getCreateBy());
        sysUserDept.setCreateTime(syncUserDeptInfo.getCreateTime());
        sysUserDept.setUpdateBy(syncUserDeptInfo.getUpdateBy());
        sysUserDept.setUpdateTime(syncUserDeptInfo.getUpdateTime());
        sysUserDept.setDelFlag(syncUserDeptInfo.getDelFlag());
        return sysUserDept;
    }

    public static SysUserDept fromSyncApprovalInfo(SyncApprovalInfo syncApprovalInfo){
        SysUserDept sysUserDept = new SysUserDept();
        sysUserDept.setUserSantongyiId(syncApprovalInfo.getUserId());
        sysUserDept.setDeptSantongyiId(syncApprovalInfo.getDeptId());
        if (syncApprovalInfo.getSort() != null) {
            sysUserDept.setUserSort((Integer.parseInt(syncApprovalInfo.getSort())));
        }
        sysUserDept.setUserRankName(syncApprovalInfo.getRankName());
        sysUserDept.setCreateBy(syncApprovalInfo.getCreateBy());
        sysUserDept.setCreateTime(syncApprovalInfo.getCreateTime());
        sysUserDept.setUpdateBy(syncApprovalInfo.getUpdateBy());
        sysUserDept.setUpdateTime(syncApprovalInfo.getUpdateTime());
        sysUserDept.setDelFlag(syncApprovalInfo.getDelFlag());
        return sysUserDept;
    }
}