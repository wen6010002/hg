//package cn.szhg.tduck.system.entity;
//
//import cn.szhg.tduck.common.entity.SysRelationBaseEntity;
//import com.baomidou.mybatisplus.annotation.TableField;
//import com.baomidou.mybatisplus.annotation.TableName;
//
//import lombok.Data;
//import lombok.EqualsAndHashCode;
//
///**
// * 用户和用户组关联 sys_group_user
// *
// * @author wcr
// */
//@Data
//@TableName("sys_group_user")
//@EqualsAndHashCode(callSuper = false)
//public class SysGroupUserEntity extends SysRelationBaseEntity<SysGroupUserEntity> {
//
//    /**
//     * 用户ID
//     */
//    @TableField(exist = false)
//    private String userId;
//
//    /**
//     * 用户组ID
//     */
//    private String groupId;
//
//    /**
//     * 用户账号
//     */
//    private String username;
//
//    /**
//     * 用户姓名
//     */
//    private String realname;
//
//
//}
