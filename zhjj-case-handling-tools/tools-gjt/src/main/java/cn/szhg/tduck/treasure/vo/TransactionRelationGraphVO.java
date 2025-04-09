package cn.szhg.tduck.treasure.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * TreasureRelationVO 关纪通银行流水交易信息对象-关系图谱封装数据对象
 *
 * @author WuChaoRun
 * @createTime 2024/3/4 15:08:53
 */
@Schema(description = "关纪通银行流水交易信息对象-关系图谱封装数据对象")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ExcelIgnoreUnannotated
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class TransactionRelationGraphVO {

    private static final long serialVersionUID = 1L;

    /**
     * 所属专案id
     */
    @Schema(description = "所属专案id")
    private String caseId;
    /**
     * 名称
     */
    @Schema(description = "名称")
    @ExcelProperty(value = "名称")
    private String name;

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
    @ExcelProperty(value = "关系名称")
    private String relation;
    /**
     * 借贷标志
     */
    @Schema(description = "借贷标志")
    @ExcelProperty(value = "借贷标志")
    private String borrowFlag;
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
