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
 * 查验流程日志统一回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckDetailWorkFlow implements Serializable {

    /** 任务类型 */
    private String taskType;

    /** 任务状态 */
    private String taskName;

    /** 任务操作 */
    private String actionName;

    /** 任务内容 */
    private String taskContent;

    /** 执行部门 */
    private String deptName;

    /** 执行人 */
    private String actionPerson;

    /** 执行时间 */
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime createTime;


}

