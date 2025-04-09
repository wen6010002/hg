package cn.szhg.tduck.treasure.dto;


import cn.hutool.core.date.DatePattern;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JointDto {





    /**
     * 账号名称
     */
    @Schema(description = "账号名称")
    @ExcelProperty(value = "账号名称")
    private String name;

    /**
     * 账号
     */
    @Schema(description = "账号")
    @ExcelProperty(value = "账号")
    private String currentCount;


    /**
     * 共同交易对手账号名称
     */
    @Schema(description = "共同交易对手账号名称")
    @ExcelProperty(value = "共同交易对手账号名称")
    private String tradingCounterpartyName;

    /**
     * 共同交易对手账号
     */
    @Schema(description = "共同交易对手账号")
    @ExcelProperty(value = "共同交易对手账号")
    private String tradingCounterpartyCount;

    /**
     * 交易总金额
     */
    @Schema(description = "交易总金额")
    @ExcelProperty(value = "交易总金额")
    private BigDecimal tradeSumAmount;


    /**
     * 交易次数
     */
    @Schema(description = "交易次数")
    @ExcelProperty(value = "交易次数")
    private Long tradeCount;

    /**
     * 借贷标志
     */
    @Schema(description = "借贷标志")
    @ExcelProperty(value = "借贷标志")
    private String borrowFlag;

    /**
     * 关系
     */
    @Schema(description = "关系")
    @ExcelProperty(value = "关系")
    private String relation;

    /**
     * 交易时间段开始
     */
    @Schema(description = "交易时间段开始")
    @ExcelProperty(value = "交易时间段开始")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime tradingTimeSlotStart;

    /**
     * 交易时间段结束
     */
    @Schema(description = "交易时间段结束")
    @ExcelProperty(value = "交易时间段结束")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime tradingTimeSlotEnd;





}
