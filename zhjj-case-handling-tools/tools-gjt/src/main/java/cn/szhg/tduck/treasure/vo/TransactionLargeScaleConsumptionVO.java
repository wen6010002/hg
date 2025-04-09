package cn.szhg.tduck.treasure.vo;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * TreasureCashVO 关纪通银行流水交易信息对象-重点消费（大额消费）封装数据对象
 *
 * @author WuChaoRun
 * @createTime 2024/3/4 15:08:53
 */
@Schema(description = "关纪通银行流水交易信息对象-重点消费（大额消费）封装数据对象")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ExcelIgnoreUnannotated
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class TransactionLargeScaleConsumptionVO {

    private static final long serialVersionUID = 1L;

    /**
     * 所属专案id
     */
    @Schema(description = "所属专案id")
    private String caseId;
    /**
     * 主键
     */
    @Schema(description = "主键")
    private String id;
    /**
     * 名称
     */
    @Schema(description = "名称")
    @ExcelProperty(value = "名称")
    private String name;
    /**
     * 本方账号
     */
    @Schema(description = "本方账号")
    @ExcelProperty(value = "本方账号")
    private String currentCount;
    /**
     * 交易金额
     */
    @Schema(description = "交易金额")
    @ExcelProperty(value = "交易金额")
    private BigDecimal amount;
    /**
     * 交易时间
     */
    @Schema(description = "交易时间")
    @ExcelProperty(value = "交易时间")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime tradingTime;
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
     * 交易对方名称
     */
    @Schema(description = "交易对方名称")
    @ExcelProperty(value = "交易对方名称")
    private String tradingCounterpartyName;
    /**
     * 交易对方账号
     */
    @Schema(description = "交易对方账号")
    @ExcelProperty(value = "交易对方账号")
    private String tradingCounterpartyCount;
    /**
     * 备注
     */
    @Schema(description = "备注")
    @ExcelProperty(value = "备注")
    private String remarks;
    /**
     * 资金来源方名称
     */
    @Schema(description = "资金来源方名称")
    @ExcelProperty(value = "资金来源方名称")
    private String resourceName;

    /**
     * 资金来源方交易总金额
     */
    @Schema(description = "资金来源方交易总金额")
    @ExcelProperty(value = "资金来源方交易总金额")
    private BigDecimal resourceTradeSumAmount;

    /**
     * 资金来源方交易次数
     */
    @Schema(description = "资金来源方交易次数")
    @ExcelProperty(value = "资金来源方交易次数")
    private Long resourceTradeCount;

    /**
     * 周期天数
     */
    @Schema(description = "周期天数")
    private Long intervalDays;

    /**
     * 偏差金额
     */
    @Schema(description = "偏差金额")
    @ExcelProperty(value = "偏差金额")
    private BigDecimal deviationAmount;
    /**
     * 资金来源类型
     */
    @Schema(description = "资金来源类型")
    private String resourceType;

    /**
     * 借贷标志
     */
    @Schema(description = "借贷标志")
    @ExcelProperty(value = "借贷标志")
    private String borrowFlag;
    /**
     * 请求参数 排序相关 { orderByColumn：column，isAsc：ascending}
     */
    @Schema(description = "请求参数,可以是排序相关 { orderByColumn：column，isAsc：ascending}，或者时间范围{createTimeStart:'2021-01-01',createTimeEnd:'2021-02-03'}等等")
    @JsonIgnore
    private Map<String, Object> params;

    @JsonIgnore
    public Map<String, Object> getParams() {
        if (params == null) {
            params = new HashMap<>(16);
        }
        return params;
    }

    public BigDecimal getDeviationAmount() {
        if (ObjectUtil.isNotNull(this.deviationAmount)) {
            return new BigDecimal("0.00");
        }
        return deviationAmount;
    }
}
