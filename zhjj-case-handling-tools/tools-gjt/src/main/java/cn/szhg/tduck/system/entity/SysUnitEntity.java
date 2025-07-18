//package cn.szhg.tduck.system.entity;
//
//import cn.szhg.tduck.common.entity.SysBaseEntity;
//import cn.szhg.tduck.common.handler.BooleanTypeHandler;
//import com.baomidou.mybatisplus.annotation.OrderBy;
//import com.baomidou.mybatisplus.annotation.TableField;
//import com.baomidou.mybatisplus.annotation.TableName;
//
//import lombok.Data;
//import lombok.EqualsAndHashCode;
//
///**
// * 关区表 sys_unit
// *
// * @author smalljop
// */
//@Data
//@TableName("sys_unit")
//@EqualsAndHashCode(callSuper = false)
//public class SysUnitEntity extends SysBaseEntity<SysUnitEntity> {
//
//    private static final long serialVersionUID = 1L;
//
//    /**
//     * 关区代码
//     */
//    @TableField("unit_code")
//    private String unitCode;
//    /**
//     * 关区名称
//     */
//    @TableField("unit_name")
//    private String unitName;
//    /**
//     * 备注
//     */
//    private String remarks;
//
//    /**
//     * 显示顺序
//     */
//    @OrderBy(asc = true)
//    private Integer sort;
//
//
//    /**
//     * 是否拥有权限
//     */
//    @TableField(typeHandler = BooleanTypeHandler.class, exist = false)
//    private Boolean auth;
//}
//
//
