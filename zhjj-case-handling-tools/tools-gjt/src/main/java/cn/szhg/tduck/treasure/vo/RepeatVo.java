package cn.szhg.tduck.treasure.vo;

import cn.hutool.core.date.DatePattern;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableField;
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
import java.util.List;
import java.util.Map;

@Schema(description = "关纪通银行流水交易信息对象-数据重复对象")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ExcelIgnoreUnannotated
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class RepeatVo {

    /**
     * 主键ID
     */
    private String id;
    /**
     * 反馈单位
     */
    @Schema(description = "反馈单位")
    @ExcelProperty(value = "反馈单位")
    private String feedbackUnit;
    /**
     * 卡种（有借记卡、存储卡、信用卡等等类型）
     */
    @Schema(description = "卡种（有借记卡、存储卡、信用卡等等类型）")
    @ExcelProperty(value = "卡种")
    private String cardType;
    /**
     * 名称
     */
    @Schema(description = "名称")
    @ExcelProperty(value = "名称")
    private String name;
    /**
     * 身份证
     */
    @Schema(description = "身份证")
    @ExcelProperty(value = "身份证")
    private String idCard;
    /**
     * 查询卡号
     */
    @Schema(description = "查询卡号")
    @ExcelProperty(value = "查询卡号")
    private String queryCardNumber;
    /**
     * 本方账号
     */
    @Schema(description = "本方账号")
    @ExcelProperty(value = "本方账号")
    private String currentCount;
    /**
     * 本方卡号
     */
    @Schema(description = "本方卡号")
    @ExcelProperty(value = "本方卡号")
    private String currentCard;
    /**
     * 借贷标志
     */
    @Schema(description = "借贷标志")
    @ExcelProperty(value = "借贷标志")
    private String borrowFlag;
    /**
     * 币种
     */
    @Schema(description = "币种")
    @ExcelProperty(value = "币种")
    private String currencyType;
    /**
     * 交易金额
     */
    @Schema(description = "交易金额")
    @ExcelProperty(value = "交易金额")
    private BigDecimal amount;
    /**
     * 交易余额
     */
    @Schema(description = "交易余额")
    @ExcelProperty(value = "交易余额")
    private BigDecimal balance;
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
     * 交易流水号
     */
    @Schema(description = "交易流水号")
    @ExcelProperty(value = "交易流水号")
    private String serialNumber;
    /**
     * 交易对方名称
     */
    @Schema(description = "交易对方名称")
    @ExcelProperty(value = "交易对方名称")
    private String tradingCounterpartyName;
    /**
     * 关系名称
     */
    @Schema(description = "关系名称")
    @TableField(exist = false)
    @ExcelProperty(value = "关系名称")
    private String relation;
    /**
     * 交易对方账号
     */
    @Schema(description = "交易对方账号")
    @ExcelProperty(value = "交易对方账号")
    private String tradingCounterpartyCount;
    /**
     * 交易对方卡号
     */
    @Schema(description = "交易对方卡号")
    @ExcelProperty(value = "交易对方卡号")
    private String tradingCounterpartyCard;
    /**
     * 交易对方证件号码
     */
    @Schema(description = "交易对方证件号码")
    @ExcelProperty(value = "交易对方证件号码")
    private String tradingCounterpartyIdCard;
    /**
     * 交易对手余额
     */
    @Schema(description = "交易对手余额")
    @ExcelProperty(value = "交易对手余额")
    private BigDecimal tradingCounterpartyBalance;
    /**
     * 交易对方开户行
     */
    @Schema(description = "交易对方开户行")
    @ExcelProperty(value = "交易对方开户行")
    private String tradingCounterpartyBank;
    /**
     * 交易网点名称
     */
    @Schema(description = "交易网点名称")
    @ExcelProperty(value = "交易网点名称")
    private String transactionProxyName;
    /**
     * 交易发生地
     */
    @Schema(description = "交易发生地")
    @ExcelProperty(value = "交易发生地")
    private String transactionAddress;
    /**
     * 商户名称
     */
    @Schema(description = "商户名称")
    @ExcelProperty(value = "商户名称")
    private String companyName;
    /**
     * 备注
     */
    @Schema(description = "备注")
    @ExcelProperty(value = "备注")
    private String remarks;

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

    /**
     * 子交易
     */
    private List<TreasureTransactionEntity> children;
}
