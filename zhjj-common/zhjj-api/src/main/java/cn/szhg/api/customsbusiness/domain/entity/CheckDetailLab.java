package cn.szhg.api.customsbusiness.domain.entity;


import cn.hutool.core.date.DatePattern;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 实验室信息统一回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckDetailLab implements Serializable {

    /** 业务类型 */
    private String serviceType;

    /** 样品名称 */
    private String genralName;

    /** 科室 */
    private String deptName;

    /** 检测机构 */
    private String testName;

    /** 贸易方式 */
    private String connectName;

    /** 查验结果 */
    private String judgeName;

    /** 业务完成时间 */
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime completeTime;

}

