package cn.szhg.mastersync.domain.entity.master;

import cn.szhg.mastersync.domain.entity.sync.SyncApprovalInfo;
import cn.szhg.mastersync.domain.entity.sync.SyncUserInfo;
import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

/**
 * @TableName sys_user
 */
@TableName(value = "sys_user")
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
    private Integer sort;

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

    public static SysUser fromSyncUserInfo(SyncUserInfo userInfo) {
        SysUser sysUser = new SysUser();
        sysUser.setRealname(userInfo.getRealname());
        sysUser.setUsername(userInfo.getUsername());
        sysUser.setEmail(userInfo.getEmail());
        sysUser.setPhone(userInfo.getPhone());
        if (StringUtils.isNumeric(userInfo.getSort())) {
            sysUser.setSort(Integer.parseInt(userInfo.getSort()));
        }
        sysUser.setRankName(userInfo.getRankName());
        sysUser.setUserAllPath(userInfo.getUserAllPath());
        sysUser.setUserSantongyiId(userInfo.getUserSantongyiId());
        sysUser.setPingyinName(userInfo.getPingyinName());
        sysUser.setDelFlag(userInfo.getDelFlag());
        sysUser.setCreateBy(userInfo.getCreateBy());
        sysUser.setCreateTime(userInfo.getCreateTime());
        sysUser.setUpdateBy(userInfo.getUpdateBy());
        sysUser.setUpdateTime(userInfo.getUpdateTime());
        return sysUser;
    }

    public static SysUser fromSyncApprovalInfo(SyncApprovalInfo approvalInfo) {
        SysUser sysUser = new SysUser();
        sysUser.setRealname(approvalInfo.getApprovalName());
        sysUser.setUsername(approvalInfo.getCustomNumber());
//        sysUser.setEmail(approvalInfo.getEmail());
//        sysUser.setPhone(approvalInfo.getPhone());
        // 必须全部是包含数字 的字符串
        if ( StringUtils.isNumeric(approvalInfo.getSort())) {
            sysUser.setSort(Integer.parseInt(approvalInfo.getSort()));
        }
        //设置责程
        sysUser.setPositionName(approvalInfo.getRankName());
        sysUser.setUserSantongyiId(approvalInfo.getUserId());
        sysUser.setDelFlag(approvalInfo.getDelFlag());
        sysUser.setCreateBy(approvalInfo.getCreateBy());
        sysUser.setCreateTime(approvalInfo.getCreateTime());
        sysUser.setUpdateBy(approvalInfo.getUpdateBy());
        sysUser.setUpdateTime(approvalInfo.getUpdateTime());
        return sysUser;
    }
}