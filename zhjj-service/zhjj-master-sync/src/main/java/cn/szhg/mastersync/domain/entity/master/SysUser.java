package cn.szhg.mastersync.domain.entity.master;

import cn.szhg.mastersync.domain.entity.sync.SyncApprovalInfo;
import cn.szhg.mastersync.domain.entity.sync.SyncUserInfo;
import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 
 * @TableName sys_user
 */
@TableName(value ="sys_user")
@Data
public class SysUser extends BaseEntity {
    /**
     * 真实名称
     */
    @TableField(value = "realname")
    private String realname;

    /**
     * 用户名I(关号)
     */
    @TableField(value = "username")
    private String username;

    /**
     * 密码
     */
    @TableField(value = "password")
    private String password;

    /**
     * 邮件
     */
    @TableField(value = "email")
    private String email;

    /**
     * 联系电话
     */
    @TableField(value = "phone")
    private String phone;

    /**
     * 用户的顺序值
     */
    @TableField(value = "sort")
    private String sort;

    /**
     * 用户的行政级别
     */
    @TableField(value = "rank_name")
    private String rankName;

    /**
     * 职务（领导）
     */
    @TableField(value = "position_name")
    private String positionName;

    /**
     * 用户的全路径
     */
    @TableField(value = "user_all_path")
    private String userAllPath;

    /**
     * 用户在三统一的id
     */
    @TableField(value = "user_santongyi_id")
    private String userSantongyiId;

    /**
     * 用户姓名的拼音
     */
    @TableField(value = "pingyin_name")
    private String pingyinName;

    public static SysUser fromSyncUserInfo(SyncUserInfo userInfo){
        SysUser sysUser = new SysUser();
        sysUser.setRealname(userInfo.getRealname());
        sysUser.setUsername(userInfo.getUsername());
        sysUser.setEmail(userInfo.getEmail());
        sysUser.setPhone(userInfo.getPhone());
        sysUser.setSort(userInfo.getSort());
        sysUser.setRankName(userInfo.getRankName());
        sysUser.setUserAllPath(userInfo.getUserAllPath());
        sysUser.setSort(userInfo.getSort());
        //!!! 使用的是去掉-后的id
        sysUser.setUserSantongyiId(userInfo.getId());
        sysUser.setPingyinName(userInfo.getPingyinName());
        sysUser.setDelFlag(userInfo.getDelFlag());
        sysUser.setCreateBy(userInfo.getCreateBy());
        sysUser.setCreateTime(userInfo.getCreateTime());
        sysUser.setUpdateBy(userInfo.getUpdateBy());
        sysUser.setUpdateTime(userInfo.getUpdateTime());
        return sysUser;
    }

    public static SysUser fromSyncApprovalInfo(SyncApprovalInfo approvalInfo){
        SysUser sysUser = new SysUser();
        sysUser.setRealname(approvalInfo.getApprovalName());
        sysUser.setUsername(approvalInfo.getCustomNumber());
//        sysUser.setEmail(approvalInfo.getEmail());
//        sysUser.setPhone(approvalInfo.getPhone());
        sysUser.setSort(approvalInfo.getSort());
        //设置责程
        sysUser.setPositionName(approvalInfo.getRankName());
//        sysUser.setUserAllPath(approvalInfo.getUserAllPath());
        sysUser.setSort(approvalInfo.getSort());
        //!!! 使用的是去掉-后的id
        sysUser.setUserSantongyiId(approvalInfo.getId());
//        sysUser.setPingyinName(approvalInfo.getPingyinName());
        sysUser.setDelFlag(approvalInfo.getDelFlag());
        sysUser.setCreateBy(approvalInfo.getCreateBy());
        sysUser.setCreateTime(approvalInfo.getCreateTime());
        sysUser.setUpdateBy(approvalInfo.getUpdateBy());
        sysUser.setUpdateTime(approvalInfo.getUpdateTime());
        return sysUser;
    }
}