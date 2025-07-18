//package cn.szhg.tduck.system.entity;
//
//import cn.szhg.tduck.common.entity.BaseEntity;
//import cn.szhg.tduck.common.handler.BooleanTypeHandler;
//import com.baomidou.mybatisplus.annotation.TableField;
//import com.baomidou.mybatisplus.annotation.TableName;
//
//import lombok.Data;
//import lombok.EqualsAndHashCode;
//
///**
// * SysXsxcDeptunitEntity
// *
// * @author WuChaoRun
// * @createTime 2023/3/9 09:20:22
// */
//@Data
//@TableName("sys_dept_unit")
//@EqualsAndHashCode(callSuper = false)
//public class SysDeptUnitEntity extends BaseEntity<SysDeptUnitEntity> {
//    /**
//     * 部门ID
//     */
//    @TableField("dept_id")
//    private String deptId;
//
//    /**
//     * 关区ID
//     */
//    @TableField("unit_id")
//    private String unitId;
//
//    /**
//     * 关区名称
//     */
//    @TableField(exist = false)
//    private String unitName;
//    /**
//     * 关区名称
//     */
//    @TableField(exist = false)
//    private String unitCode;
//    /**
//     * 关区名称
//     */
//    @TableField(exist = false)
//    private String deptName;
//
//    /**
//     * 是否拥有
//     */
//    @TableField(typeHandler = BooleanTypeHandler.class, exist = false)
//    private Boolean auth;
//
//}
