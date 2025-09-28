package cn.szhg.api.customsbusiness.dto.check;

import cn.szhg.base.request.PageRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


/**
 * 货运查验监督统一入参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckDetailRequestDto extends PageRequest implements Serializable {


    /** 问题主体 */
    private String entityName;

    /** 问题主体类型 */
    private String entityType;

    /** 人员 */
    private String personName;

    /** 人员类型 */
    private String personType;

    /** 报关单号 */
    private String entryId;

    /** 查验任务单号 */
    private String recordNo;

    /** 进出境 */
    private String flag;

    /** 科室 */
    private String deptName;

    /** 运输方式 */
    private String trafMode;

    /** 关区 */
    private String customsCode;

    /** 问题开始时间 */
    private String startTime;

    /** 问题结束时间 */
    private String endTime;

    /** 线索号 */
    private String id;

    /** 模型代码 */
    private String modelCode;

    /** 许可证编号 */
    private String licenseNoClean;

    public CheckDetailRequestDto(String entityName, String entityType,String personName, String personType,String flag,
                                 String deptName,String trafMode, String customsCode,String startTime, String endTime,String modelCode) {
        this.entityName = entityName;
        this.entityType = entityType;
        this.personName = personName;
        this.personType = personType;
        this.flag = flag;
        this.deptName = deptName;
        this.trafMode = trafMode;
        this.customsCode = customsCode;
        this.startTime = startTime;
        this.endTime = endTime;
        this.modelCode = modelCode;
    }
    public CheckDetailRequestDto() {}

}

