//package cn.szhg.tduck.system.entity;
//
//import cn.szhg.tduck.common.entity.SysBaseEntity;
//import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
//import com.alibaba.excel.annotation.ExcelProperty;
//import com.baomidou.mybatisplus.annotation.TableName;
//
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Size;
//import lombok.Data;
//import lombok.EqualsAndHashCode;
//
///**
// * 字典类型表 sys_dict_type
// *
// * @author smalljop
// */
//@Data
//@ExcelIgnoreUnannotated
//@TableName("sys_dict_type")
//@EqualsAndHashCode(callSuper = false)
//public class SysDictTypeEntity extends SysBaseEntity<SysDictTypeEntity> {
//
//
//    /**
//     * 字典名称
//     */
//    @ExcelProperty(value = "字典名称")
//    @NotBlank(message = "字典名称不能为空")
//    @Size(max = 100, message = "字典类型名称长度不能超过100个字符")
//    private String dictName;
//
//    /**
//     * 字典类型
//     */
//    @ExcelProperty(value = "字典类型")
//    @NotBlank(message = "字典类型不能为空")
//    @Size(max = 100, message = "字典类型类型长度不能超过100个字符")
//    private String dictType;
//
//    /**
//     * 状态（0正常 1停用）
//     * {@link com.tduck.cloud.system.constant.enums.SystemStatusEnum}*
//     */
////    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
////    @ExcelDictFormat(readConverterExp = "0=正常,1=停用")
//    private String status;
//
//    @ExcelProperty(value = "备注")
//    private String remarks;
//
//}
