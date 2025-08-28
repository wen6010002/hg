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

/**
 * 中控未查验总览页查验记录详情回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class HitNotCheckInformation implements Serializable {

    /** 修改时间 */
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private String updateTime;

    /** 出来结果 */
    private String result;

    /** 部门 */
    private String deptName;

    /** 科长 */
    private String chief;
}

