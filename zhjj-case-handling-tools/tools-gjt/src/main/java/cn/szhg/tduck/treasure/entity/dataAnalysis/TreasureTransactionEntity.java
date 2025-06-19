package cn.szhg.tduck.treasure.entity.dataAnalysis;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.util.HashUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import cn.szhg.tduck.common.util.LocalDateTimeDeserializer1;
import cn.szhg.tduck.common.util.LocalDateTimeSerializer1;
import cn.szhg.tduck.treasure.constants.TreasureConstants;
import cn.szhg.tduck.treasure.constants.enums.QueryMethodEnum;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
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
import lombok.experimental.FieldNameConstants;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 银行流水交易信息对象 treasure_transaction
 *
 * @author tduck
 * @date 2023-12-04 15:06:17
 */
@Schema(description = "关纪通银行流水交易信息对象")
@Data
@TableName("treasure_transaction")
@FieldNameConstants
@NoArgsConstructor
@AllArgsConstructor
@ExcelIgnoreUnannotated
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class TreasureTransactionEntity extends TreasureBaseEntity<TreasureTransactionEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 反馈单位
     */
    @Schema(description = "重复数据标识")
    @ExcelProperty(value = "重复数据标识")
    private String codeStr;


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
     * 重点日期
     */
    @Schema(description = "重点日期")
    @ExcelProperty(value = "重点日期")
    private String importantDate;

    /**
     * 重点金额
     */
    @Schema(description = "重点金额")
    @ExcelProperty(value = "重点金额")
    private BigDecimal importantAmount;
    /**
     * 备注
     */
    @Schema(description = "备注")
    @ExcelProperty(value = "备注")
    private String remarks;
    /**
     * 流水属性
     */
    @Schema(description = "流水属性")
    @ExcelProperty(value = "流水属性")
    private String statementAttributes;
    /**
     * 来源id(文件id)
     */
    @Schema(description = "来源id(文件id)")
    private String sourceId;
    /**
     * 所属专案id
     */
    @Schema(description = "所属专案id")
    private String caseId;

    /**
     * 哈希值-mix算法
     */
    @Schema(description = "哈希值-mix算法")
    private Long hashMix;
    /**
     * 哈希值-Hf算法
     */
    @Schema(description = "哈希值-Hf算法")
    private Long hashHf;



    @Schema(description = "文件名称")
    @TableField(exist = false)
    private String fileName;

    @Schema(description = "表格名称")
    @TableField(exist = false)
    private String sheetName;

    /**
     * 哈希值-mix算法
     */
    @Schema(description = "哈希值-mix算法All")
    @TableField(exist = false)
    private Long hashMixAll;
    /**
     * 哈希值-Hf算法
     */
    @Schema(description = "哈希值-Hf算法All")
    @TableField(exist = false)
    private Long hashHfAll;

    /**
     * 是否使用屏蔽规则
     */
    @Schema(description = "是否使用屏蔽规则")
    @TableField(exist = false)
    private Boolean enableShield;

    /**
     * 是否使用收入规则
     */
    @Schema(description = "是否使用收入规则")
    @TableField(exist = false)
    private Boolean enableIncome;



    /**
     * 理财规则类型
     * { label: '含有理财', value: 'INCLUDE' },
     * { label: '并有理财', value: 'EQ' },
     * { label: '只有理财', value: 'FULL_EQ' },
     * { label: '没有理财', value: 'NOT_INCLUDE' }
     */
    @Schema(description = "理财规则类型")
    @TableField(exist = false)
    private String financeType;

    /**
     * 现金规则类型
     * { label: '含有理财', value: 'INCLUDE' },
     * { label: '并有理财', value: 'EQ' },
     * { label: '只有理财', value: 'FULL_EQ' },
     * { label: '没有理财', value: 'NOT_INCLUDE' }
     */
    @Schema(description = "现金规则类型")
    @TableField(exist = false)
    private String cashType;


    /**
     * 交易总金额
     */
    @Schema(description = "交易总金额")
    @TableField(exist = false)
    private BigDecimal tradeSumAmount;

    /**
     * 交易次数
     */
    @Schema(description = "交易次数")
    @TableField(exist = false)
    private Long tradeCount;

    /**
     * 周期天数
     */
    @Schema(description = "周期天数")
    @TableField(exist = false)
    private Long intervalDays;
    /**
     * 交易标志('收入'、'支出'、'理财收入'、'理财支出'）
     */
    @Schema(description = "交易标志")
    @TableField(exist = false)
    private String tradingFlag;
    /**
     * 交易时间段
     */
    @Schema(description = "交易时间段")
    @TableField(exist = false)
    private String tradingTimeSlot;

    /**
     * 交易时间段格式，有 '%Y-%m-%d' 和 '%Y-%m'
     */
    @Schema(description = "交易时间段格式")
    @TableField(exist = false)
    private String tradingTimeSlotFormat;

    /**
     * 创建时间2
     **/
    @Schema(title = "createTime1", description = "创建时间1")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS")
    @JsonDeserialize(using = LocalDateTimeDeserializer1.class)
    @JsonSerialize(using = LocalDateTimeSerializer1.class)
    private LocalDateTime createTime1;

    /**
     * 交易时间段开始
     */
    @Schema(description = "交易时间段开始")
    @TableField(exist = false)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime tradingTimeSlotStart;

    /**
     * 交易时间段结束
     */
    @Schema(description = "交易时间段结束")
    @TableField(exist = false)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime tradingTimeSlotEnd;



/**
     * 获取哈希值-mix*
     *
     * @return 哈希值
     */

    public Long getHashMixAll() {
        if (ObjectUtil.isNull(this.hashMix)) {
//            hash字符串拼接为： 名称+本方账号+本方卡号（当本方账号为空时）
//            +借贷标志+币种+交易金额+交易余额+交易时间+交易流水号
//            +交易对方名称+交易对方账号+交易对方卡号（当交易对方账号为空时）
            return HashUtil.mixHash(this.name + this.currentCount + (StrUtil.isEmpty(this.currentCount) ? this.currentCard : "")
                    + this.borrowFlag + this.currencyType + this.amount + this.balance + this.tradingTime + this.serialNumber
                    + this.tradingCounterpartyName + this.tradingCounterpartyCount + (StrUtil.isEmpty(this.tradingCounterpartyCount) ? this.tradingCounterpartyCard : "")
            );
        }
        return this.hashMix;
    }


/**
     * 获取哈希值-Hf*
     *
     * @return 哈希值
     */

    public Long getHashHfAll() {
        if (ObjectUtil.isNull(this.hashHf)) {
//            hash字符串拼接为： 名称+本方账号+本方卡号（当本方账号为空时）
//            +借贷标志+币种+交易金额+交易余额+交易时间+交易流水号
//            +交易对方名称+交易对方账号+交易对方卡号（当交易对方账号为空时）
            return HashUtil.hfHash(this.name + this.currentCount + (StrUtil.isEmpty(this.currentCount) ? this.currentCard : "")
                    + this.borrowFlag + this.currencyType + this.amount + this.balance + this.tradingTime + this.serialNumber
                    + this.tradingCounterpartyName + this.tradingCounterpartyCount + (StrUtil.isEmpty(this.tradingCounterpartyCount) ? this.tradingCounterpartyCard : "")
            );
        }
        return this.hashHf;
    }






    /**
     * 获取哈希值-mix*
     *
     * @return 哈希值
     */
    public Long getHashMix() {
        if (ObjectUtil.isNull(this.hashMix)) {
//            hash字符串拼接为：
//            借贷标志+交易金额+交易余额+交易时间
            return HashUtil.mixHash(this.borrowFlag+this.amount+this.balance+this.tradingTime);
        }
        return this.hashMix;
    }

    /**
     * 获取哈希值-Hf*
     *
     * @return 哈希值
     */
    public Long getHashHf() {
        if (ObjectUtil.isNull(this.hashHf)) {
//            hash字符串拼接为：
//            借贷标志+币种+交易金额+交易余额+交易时间
            return HashUtil.hfHash(
                     this.borrowFlag +this.amount + this.balance + this.tradingTime);
        }
        return this.hashHf;
    }

    /**
     * 是否使用屏蔽规则
     *
     * @return 是否
     */
    public Boolean getEnableShield() {
        if (ObjectUtil.isNull(this.enableShield)) {
            return false;
        }
        return this.enableShield;
    }

    /**
     * 是否使用收入规则
     *
     * @return 是否
     */
    public Boolean getEnableIncome() {
        if (ObjectUtil.isNull(this.enableIncome)) {
            return false;
        }
        return this.enableIncome;
    }

    /**
     * 获取理财类型
     * <pre>{ label: '含有理财', value: 'INCLUDE' },
     * { label: '并有理财', value: 'EQ' },
     * { label: '只有理财', value: 'FULL_EQ' },
     * { label: '没有理财', value: 'NOT_INCLUDE' }
     * </pre>
     *
     * @return 理财类型
     */
    public String getFinanceType() {
        if (ObjectUtil.isNull(this.financeType)) {
            return QueryMethodEnum.INCLUDE.getCode();
        }
        return this.financeType;
    }

    /**
     * 获取交易时间段格式
     *
     * @return 交易时间段格式
     */
    public String getTradingTimeSlotFormat() {
        if (ObjectUtil.isNull(this.tradingTimeSlotFormat)) {
            return TreasureConstants.DEFAULT_TRADING_TIME_SLOT_FORMAT;
        }
        return this.tradingTimeSlotFormat;
    }

}
