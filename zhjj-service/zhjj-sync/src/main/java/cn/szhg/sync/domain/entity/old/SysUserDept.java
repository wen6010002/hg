package cn.szhg.sync.domain.entity.old;

import cn.szhg.sync.domain.entity.sync.SyncUserDeptInfo;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户-部门表
 * @TableName sys_user_dept
 */
@TableName(value ="sys_user_dept")
@Data
public class SysUserDept implements Serializable {
    /**
     * 编号
     */
    @TableId(value = "id")
    private String id;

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
     * 用户在部门对应的排序值
     */
    @TableField(value = "user_sort")
    private String userSort;

    /**
     * 0: 该用户属于隶属关   1： 该用户属于职能单位
     */
    @TableField(value = "user_flag")
    private String userFlag;

    /**
     * 创建人
     */
    @TableField(value = "create_by")
    private String createBy;

    /**
     * 创建时间
     */
    @TableField(value = "create_date")
    private LocalDateTime createDate;

    /**
     * 修改人
     */
    @TableField(value = "update_by")
    private String updateBy;

    /**
     * 修改时间
     */
    @TableField(value = "update_date")
    private LocalDateTime updateDate;

    /**
     * 数据有效性标志
     */
    @TableField(value = "del_flag")
    private String delFlag;

    /**
     * 用户的职级
     */
    @TableField(value = "user_rank_name")
    private String userRankName;

    /**
     * 
     */
    @TableField(value = "update_time")
    private LocalDateTime updateTime;

    /**
     * 
     */
    @TableField(value = "create_time")
    private LocalDateTime createTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    public static SysUserDept of(SyncUserDeptInfo syncUserDeptInfo) {
        SysUserDept sysUserDept = new SysUserDept();
        sysUserDept.setId(syncUserDeptInfo.getId());
        sysUserDept.setUserId(syncUserDeptInfo.getUserId());
        sysUserDept.setDeptId(syncUserDeptInfo.getDeptId());
        sysUserDept.setUserSort(syncUserDeptInfo.getUserSort());
        sysUserDept.setCreateBy(syncUserDeptInfo.getCreateBy());
        sysUserDept.setCreateDate(syncUserDeptInfo.getCreateTime());
        sysUserDept.setUpdateBy(syncUserDeptInfo.getUpdateBy());
        sysUserDept.setUpdateDate(syncUserDeptInfo.getUpdateTime());
        sysUserDept.setDelFlag(syncUserDeptInfo.getDelFlag());
        sysUserDept.setUserRankName(syncUserDeptInfo.getUserRankName());
        sysUserDept.setUpdateTime(syncUserDeptInfo.getUpdateTime());
        sysUserDept.setCreateTime(syncUserDeptInfo.getCreateTime());
        return sysUserDept;
    }
}