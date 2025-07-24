package cn.szhg.tduck.treasure.vo;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;

import cn.szhg.tduck.treasure.constants.enums.QueryMethodEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * QueryResultRequest 结果查询请求
 *
 * @author WuChaoRun
 * @createTime 2023/12/4 16:11:36
 */
@Schema(description = "结果查询请求")
@Data
public class QueryRequestVO {
    /**
     * 查询条件 集合
     */
    @Schema(description = "查询条件集合")
    private QueryConditionGroupVO conditionList;
    /**
     * 所属专案id
     */
    @NotNull
    @Schema(description = "所属专案id")
    private String caseId;
    /**
     * 名称
     */
    @Schema(description = "名称")
    private String name;
    /**
     * 交易对方名称
     */
    @Schema(description = "交易对方名称")
    private String tradingCounterpartyName;
    /**
     * 借贷标志
     */
    @Schema(description = "借贷标志")
    private String borrowFlag;
    /**
     * 币种
     */
    @Schema(description = "币种")
    private String currencyType;
    /**
     * 每页显示条数，默认 10*
     */
    @Schema(description = "每页显示条数，默认 10")
    private Long size;
    /**
     * 当前页*
     */
    @Schema(description = "当前页")
    private Long current;

    /**
     * 排序字段*
     */
    @Schema(description = "排序字段")
    private String orderByColumn;

    /**
     * 理财规则类型
     */
    @Schema(description = "理财规则类型")
    private String financeType;

    /**
     * 交易金额
     */
    @Schema(description = "交易金额")
    private BigDecimal amount;

    /**
     * 重点日期
     *
     */
    @Schema(description = "重点日期")
    private String importantDate;
    /**
     * 是否使用屏蔽规则
     */
    @Schema(description = "是否使用屏蔽规则，true表示使用屏蔽规则，false表示不使用")
    private Boolean enableShield;
    /**
     * 是否使用借贷标志,借贷标志：双向还是单项,true表示单项,false表示双向.双向表示会一起查询进和出的，单项会分别查询进和出的。如双向：张三-李四的交易200,切换单向，张三->李四的交易150，李四->张三的交易50。"
     */
    @Schema(description = "是否使用借贷标志,借贷标志：双向还是单项,true表示单项,false表示双向.双向表示会一起查询进和出的，单项会分别查询进和出的。如双向：张三-李四交易200,切换单向，张三->李四交易150，李四->张三交易50。\"")
    private Boolean enableBorrowFlag;
    /**
     * 是否屏蔽核心点：是否屏蔽核心点：true表示勾选表示查询时会屏蔽掉名称和交易对方名称一样的数据，false表示不勾选表示查询时会包含名称和交易对方名称一样的数据
     */
    @Schema(description = "是否屏蔽核心点：是否屏蔽核心点：true表示勾选表示查询时会屏蔽掉名称和交易对方名称一样的数据，false表示不勾选表示查询时会包含名称和交易对方名称一样的数据")
    private Boolean enableCore;
    /**
     * 请求参数 排序相关 { orderByColumn：column，isAsc：ascending}
     */
    @Schema(description = "请求参数 排序相关 { orderByColumn：column，isAsc：ascending}")
    private Map<String, Object> params;

    public Map<String, Object> getParams() {
        if (ObjectUtil.isNull(params)) {
            params = new HashMap<>(16);
        }
        return params;
    }

    public String getOrderByColumn() {
        return StrUtil.toUnderlineCase(this.orderByColumn);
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
     * 是否使用借贷标志
     *
     * @return 是否
     */
    public Boolean getEnableBorrowFlag() {
        if (ObjectUtil.isNull(this.enableBorrowFlag)) {
            return false;
        }
        return this.enableBorrowFlag;
    }

    /**
     * 是否使用借贷标志
     *
     * @return 是否
     */
    public Boolean getEnableCore() {
        if (ObjectUtil.isNull(this.enableCore)) {
            return false;
        }
        return this.enableCore;
    }
}
