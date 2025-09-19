package cn.szhg.api.customsbusiness.dto.cross;

import cn.szhg.base.request.PageRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


/**
 * 跨境电商监督统一入参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CrossDetailRequestDto extends PageRequest implements Serializable {

    /** 提运单号 */
    private String billNO;

    /** 清单单号 */
    private String invtNO;

    /** 问题主体 */
    private String entityName;

    /** 问题主体类型 */
    private String entityType;

    /** 进出境 */
    private String flag;

    /** 关区 */
    private String customsCode;

    /** 问题开始时间 */
    private String startTime;

    /** 问题结束时间 */
    private String endTime;


}

