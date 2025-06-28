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

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * TreasureCashVO 关纪通银行流水交易信息对象-现金存取封装数据对象
 *
 * @author WuChaoRun
 * @createTime 2024/3/4 15:08:53
 */
@Schema(description = "关纪通银行流水交易信息对象-现金存取封装数据对象")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ExcelIgnoreUnannotated
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class TransactionCashVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * 交易人关系
     */
    @Schema(description = "关系")
    @ExcelProperty(value = "关系")
    private String groupName;


    /**
     * 交易人关系
     */
    @Schema(description = "关系")
    @ExcelProperty(value = "关系")
    private String relation;

    /**
     * 取出方交易地点
     */
    @Schema(description = "取出方交易地点")
    @ExcelProperty(value = "取出方交易地点")
    private List<String> transactionProxyNameE;


    /**
     * 存入方交易地点
     */
    @Schema(description = "存入方交易地点")
    @ExcelProperty(value = "存入方交易地点")
    private List<String> transactionProxyNameI;

    /**
     * 所属专案id
     */
    @Schema(description = "所属专案id")
    private String caseId;


    /**
     * 存储方名称
     */
    @Schema(description = "存储方名称")
    @ExcelProperty(value = "存储方名称")
    private String storeName;


    /**
     * 存储方交易总金额
     */
    @Schema(description = "存储方交易总金额")
    @ExcelProperty(value = "存储方交易总金额")
    private BigDecimal storeTradeSumAmount;

    /**
     * 存储方交易次数
     */
    @Schema(description = "存储方交易次数")
    @ExcelProperty(value = "存储方交易次数")
    private Long storeTradeCount;
    /**
     * 支取方名称
     */
    @Schema(description = "支取方名称")
    @ExcelProperty(value = "支取方名称")
    private String payName;
    /**
     * 支取方名称列表
     */
    @Schema(description = "支取方名称列表")
    private String payNameList;

    /**
     * 支取方交易总金额
     */
    @Schema(description = "支取方交易总金额")
    @ExcelProperty(value = "支取方交易总金额")
    private BigDecimal payTradeSumAmount;

    /**
     * 支取方交易次数
     */
    @Schema(description = "支取方交易次数")
    @ExcelProperty(value = "支取方交易次数")
    private Long payTradeCount;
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

    /**
     * 所属区域名称
     */
    @Schema(description = "所属区域名称")
    private String address;

    /**
     * 周期天数
     */
    @Schema(description = "周期天数")
    private Long intervalDays;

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

}
