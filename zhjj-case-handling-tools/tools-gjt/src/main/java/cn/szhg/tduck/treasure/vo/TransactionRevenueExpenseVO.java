package cn.szhg.tduck.treasure.vo;

import cn.hutool.core.util.ObjectUtil;
import cn.szhg.tduck.treasure.constants.enums.QueryMethodEnum;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonIgnore;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * TransactionRevenueExpenseVO 关纪通-收支饼图数据封装对象
 *
 * @author WuChaoRun
 * @createTime 2024/4/1 14:34:22
 */
@Schema(description = "关纪通-收支饼图数据封装对象")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class TransactionRevenueExpenseVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 所属专案id
     */
    @Schema(description = "所属专案id")
    private String caseId;

    /**
     * 交易时间段
     */
    @Schema(description = "交易时间段")
    @ExcelProperty(value = "交易时间段")
    private String tradingTimeSlot;

    /**
     * 交易标志('收入'、'支出'、'理财收入'、'理财支出'）
     */
    @Schema(description = "交易标志")
    @ExcelProperty(value = "交易标志")
    private String tradingFlag;

    /**
     * 交易总金额
     */
    @Schema(description = "交易总金额")
    @ExcelProperty(value = "交易总金额")
    private BigDecimal tradeSumAmount;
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
     * 本方卡号
     */
    @Schema(description = "本方卡号")
    @ExcelProperty(value = "本方卡号")
    private String currentCard;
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
     * 最低金额设置
     */
    @Schema(description = "最低金额设置")
    @ExcelProperty(value = "最低金额设置")
    private BigDecimal amount;
    /**
     * 交易时间段格式，有 '%Y-%m-%d' 和 '%Y-%m' 和 '%Y'
     */
    @Schema(description = "交易时间段格式")
    @TableField(exist = false)
    private String tradingTimeSlotFormat;

    /**
     * 是否使用屏蔽规则
     */
    @Schema(description = "是否使用屏蔽规则")
    private Boolean enableShield;

    /**
     * 是否使用收入规则
     */
    @Schema(description = "是否使用收入规则")
    private Boolean enableIncome;

    /**
     * 理财规则类型
     * { label: '含有理财', value: 'INCLUDE' },
     * { label: '并有理财', value: 'EQ' },
     * { label: '只有理财', value: 'FULL_EQ' },
     * { label: '没有理财', value: 'NOT_INCLUDE' }
     */
    @Schema(description = "理财规则类型")
    private String financeType;

    /**
     * 现金规则类型
     * { label: '含有理财', value: 'INCLUDE' },
     * { label: '并有理财', value: 'EQ' },
     * { label: '只有理财', value: 'FULL_EQ' },
     * { label: '没有理财', value: 'NOT_INCLUDE' }
     */
    @Schema(description = "现金规则类型")
    private String cashType;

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
     * 获取现金类型
     * <pre>{ label: '含有现金', value: 'INCLUDE' },
     * { label: '并有现金', value: 'EQ' },
     * { label: '只有现金', value: 'FULL_EQ' },
     * { label: '没有现金', value: 'NOT_INCLUDE' }
     * </pre>
     *
     * @return 现金类型
     */
    public String getCashType() {
        if (ObjectUtil.isNull(this.cashType)) {
            return QueryMethodEnum.INCLUDE.getCode();
        }
        return this.cashType;
    }

}
