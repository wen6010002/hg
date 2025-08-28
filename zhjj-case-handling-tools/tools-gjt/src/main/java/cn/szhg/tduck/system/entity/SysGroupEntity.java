//package cn.szhg.tduck.system.entity;
//
//import cn.szhg.tduck.common.entity.SysBaseEntity;
//import com.baomidou.mybatisplus.annotation.TableField;
//import com.baomidou.mybatisplus.annotation.TableName;
//
//import lombok.Data;
//import lombok.EqualsAndHashCode;
//
//import java.util.List;
//
///**
// * 用户组 sys_group
// *
// * @author wcr
// */
//@Data
//@TableName("sys_group")
//@EqualsAndHashCode(callSuper = false)
//public class SysGroupEntity extends SysBaseEntity<SysGroupEntity> {
//
//    /**
//     * 授权组名称
//     */
//    private String groupName;
//
//    /**
//     * 用户列表对象
//     */
//    @TableField(exist = false)
//    private List<SysGroupUserEntity> users;
//
//
//}
