package cn.szhg.tduck.treasure.vo.commonTrader;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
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
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.text.Collator;
import java.time.LocalDateTime;
import java.util.*;

/**
 * TransactionJointVO 关纪通银行流水交易信息对象-共同交易封装数据对象
 *
 * @author WuChaoRun
 * &#064;createTime  2024/3/4 15:08:53
 */
@Schema(description = "关纪通银行流水交易信息对象-共同交易封装数据对象")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ExcelIgnoreUnannotated
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class TransactionJointVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * 所属专案id
     */
    @Schema(description = "所属专案id")
    private String caseId;
    /**
     * 本方1
     */
    @Schema(description = "本方1")
    @ExcelProperty(value = "本方1")
    private String name;

    /**
     * 本方2
     */
    @Schema(description = "本方2")
    @ExcelProperty(value = "本方2")
    private String name2;

    /**
     * 共同交易对手账号名称
     */
    @Schema(description = "共同交易对手账号名称")
    @ExcelProperty(value = "共同交易对手账号名称")
    private String tradingCounterpartyName;


//    /**
//     * 账号名称列表
//     */
//    @Schema(description = "账号名称列表")
//    private List<String> nameList;
    /**
     * 账号
     */
    @Schema(description = "账号")
    @ExcelProperty(value = "账号")
    private String currentCount;
    /**
     * 账号
     */
    @Schema(description = "账号列表")
    private List<String> currentCountList;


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
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime tradingTimeSlotStart;

    /**
     * 交易时间段结束
     */
    @Schema(description = "交易时间段结束")
    @ExcelProperty(value = "交易时间段结束")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime tradingTimeSlotEnd;


    /**
     * 共同交易对手数量
     */
    @Schema(description = "共同交易对手数量")
    @JsonIgnore
    private Integer size;


    /**
     * 分组类型
     */
    @Schema(description = "分组类型")
    @JsonIgnore
    private String groupByFlag;


    /**
     * 姓名组
     */
    @Schema(description = "姓名组")
    @ExcelProperty(value = "姓名组")
    private String groupName;


    /**
     * 屏蔽标志
     */
    @Schema(description = "屏蔽规则")
    @JsonIgnore
    private Boolean enableShield;
    /**
     * 请求参数 排序相关 { orderByColumn：column，isAsc：ascending}
     */
    @Schema(description = "请求参数,可以是排序相关 { orderByColumn：column，isAsc：ascending}，或者时间范围{createTimeStart:'2021-01-01',createTimeEnd:'2021-02-03'}等等")
    @JsonIgnore
    private Map<String, Object> params;

    @Schema(description = "排序")
    private String orderByColumn;


    private List<String> names;



    @JsonIgnore
    public Map<String, Object> getParams() {
        if (params == null) {
            params = new HashMap<>(16);
        }
        return params;
    }

    public List<String> getNameList() {
        if (StrUtil.isBlank(this.name)) {
            return new ArrayList<>();
        }
        return Arrays.asList(this.name.split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR));
    }

    public List<String> getCurrentCountList() {
        if (StrUtil.isBlank(this.currentCount)) {
            return new ArrayList<>();
        }
        return Arrays.asList(this.currentCount.split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR));
    }


    public void buildGroupName() {
        String name = this.name;
        String counterParty = this.name2;
        if (name != null && counterParty != null && !(name.isEmpty() || counterParty.isEmpty())){
            String[] chineseArray = {name, counterParty};
            Collator collator = Collator.getInstance(Locale.CHINA);
            Arrays.sort(chineseArray, collator::compare);
            this.groupName = String.join("-", chineseArray);
        }

    }
}
