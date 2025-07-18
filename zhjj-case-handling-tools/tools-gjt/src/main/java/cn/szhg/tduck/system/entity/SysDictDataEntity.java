//package cn.szhg.tduck.system.entity;
//
//import cn.szhg.tduck.common.entity.SysBaseEntity;
//import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
//import com.alibaba.excel.annotation.ExcelProperty;
//import com.baomidou.mybatisplus.annotation.OrderBy;
//import com.baomidou.mybatisplus.annotation.TableName;
//
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Size;
//import lombok.Data;
//import lombok.EqualsAndHashCode;
//
///**
// * 字典数据表 sys_dict_data
// *
// * @author smalljop
// */
//@Data
//@ExcelIgnoreUnannotated
//@TableName("sys_dict_data")
//@EqualsAndHashCode(callSuper = false)
//public class SysDictDataEntity extends SysBaseEntity<SysDictDataEntity> {
//
//    /**
//     * 字典排序
//     */
//    @ExcelProperty(value = "字典排序")
//    @OrderBy(asc = true)
//    private Integer sort;
//
//    /**
//     * 字典标签
//     */
//    @ExcelProperty(value = "字典标签")
//    @NotBlank(message = "字典标签不能为空")
//    @Size(max = 100, message = "字典标签长度不能超过100个字符")
//    private String dictLabel;
//
//    /**
//     * 字典键值
//     */
//    @ExcelProperty(value = "字典键值")
//    @NotBlank(message = "字典键值不能为空")
//    @Size(max = 100, message = "字典键值长度不能超过100个字符")
//    private String dictValue;
//
//    /**
//     * 字典类型
//     */
//    @ExcelProperty(value = "字典类型")
//    @NotBlank(message = "字典类型不能为空")
//    @Size(max = 100, message = "字典类型长度不能超过100个字符")
//    private String dictType;
//
//    /**
//     * 样式属性（其他样式扩展）
//     */
//    @Size(max = 100, message = "样式属性长度不能超过100个字符")
//    private String cssClass;
//
//    /**
//     * 表格字典样式
//     */
//    private String listClass;
//
//    /**
//     * 是否默认（Y是 N否）
//     */
////    @ExcelProperty(value = "是否默认", converter = ExcelDictConvert.class)
////    @ExcelDictFormat(readConverterExp = "Y=是,N=否")
//    private String isDefault;
//
//    /**
//     * 状态（0正常 1停用）
//     * {@link com.tduck.cloud.system.constant.enums.SystemStatusEnum}*
//     */
////    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
////    @ExcelDictFormat(readConverterExp = "0=正常,1=停用")
//    private String status;
//
//    /**
//     * 备注
//     */
//    private String remarks;
//
//}
