package cn.szhg.smartbrain.modeling.vo.exportClues;


import cn.szhg.base.utils.excel.annotation.ExcelPropertyType;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 线索导出-线索总览回参
 */
@Data
public class ExportCluesVo implements Serializable {

    /** 业务领域 */
    @ExcelProperty(value = "业务领域", index = 0)
    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.EXPORT)
    private String modelFiled;

    /** 模型名称 */
    @ExcelProperty(value = "模型名称", index = 1)
    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.EXPORT)
    private String modelCode;

    /** 线索号 */
    @ExcelProperty(value = "线索号", index = 2)
    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.EXPORT)
    private String clueId;

    /** 派驻组 */
    @ExcelProperty(value = "派驻组", index = 3)
    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.EXPORT)
    private String residentTeam;

    /** 关区代码 */
    @ExcelProperty(value = "关区代码", index = 4)
    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.EXPORT)
    private String customsCode;

    /** 推送时间 */
    @ExcelProperty(value = "推送时间", index = 5)
    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.EXPORT)
    private String createTime;

    /** 操作时间 */
    @ExcelProperty(value = "操作时间", index = 6)
    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.EXPORT)
    private String operateTime;

    /** 线索状态 */
    @ExcelProperty(value = "线索状态", index = 7)
    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.EXPORT)
    private String state;

    /** 办理时效  */
    @ExcelProperty(value = "办理时效", index = 8)
    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.EXPORT)
    private Float duration;

    /** 操作人 */
    @ExcelProperty(value = "操作人", index = 9)
    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.EXPORT)
    private String operate;

    /** 反馈情况 */
    @ExcelProperty(value = "反馈情况", index = 10)
    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.EXPORT)
    private String operateReason;


}

