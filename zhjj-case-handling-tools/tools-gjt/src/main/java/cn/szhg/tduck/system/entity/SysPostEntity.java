//package cn.szhg.tduck.system.entity;
//
//import cn.szhg.tduck.common.entity.SysBaseEntity;
//import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
//import com.alibaba.excel.annotation.ExcelProperty;
//import com.baomidou.mybatisplus.annotation.TableName;
//
//import lombok.Data;
//import lombok.EqualsAndHashCode;
//
///**
// * 岗位表 sys_post
// *
// * @author smalljop
// */
//@Data
//@ExcelIgnoreUnannotated
//@TableName("sys_post")
//@EqualsAndHashCode(callSuper = false)
//public class SysPostEntity extends SysBaseEntity<SysPostEntity> {
//
//    private static final long serialVersionUID = 1L;
//
//    /**
//     * 岗位编码
//     */
//    @ExcelProperty(value = "岗位编码")
//    private String postCode;
//
//    /**
//     * 岗位名称
//     */
//    @ExcelProperty(value = "岗位名称")
//    private String postName;
//
//    /**
//     * 岗位排序
//     */
//    @ExcelProperty(value = "岗位层级")
//    private String level;
//
//    /**
//     * 领导岗位
//     */
//    private Integer leaderPost;
//
//    /**
//     * 状态（0正常 1停用）
//     * {@link com.tduck.cloud.system.constant.enums.SystemStatusEnum}*
//     */
////    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
////    @ExcelDictFormat(readConverterExp = "0=正常,1=停用")
//    private String status;
//
//    /***
//     * 备注
//     */
//    private String remarks;
//
//}
