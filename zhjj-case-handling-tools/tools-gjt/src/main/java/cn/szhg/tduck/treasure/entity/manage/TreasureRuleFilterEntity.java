package cn.szhg.tduck.treasure.entity.manage;

import cn.hutool.core.util.ObjectUtil;
import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import cn.szhg.tduck.treasure.constants.TreasureConstants;
import cn.szhg.tduck.treasure.constants.enums.QueryMethodEnum;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.OrderBy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;

/**
 * 关纪通-过滤规则管理对象 treasure_rule_filter
 *
 * @author tduck
 * @date 2024-03-29 14:25:52
 */
@Schema(description = "关纪通-过滤规则管理对象")
@Data
@TableName("treasure_rule_filter")
@Accessors(chain = true)
@ExcelIgnoreUnannotated
@EqualsAndHashCode(callSuper = false)
public class TreasureRuleFilterEntity extends TreasureBaseEntity<TreasureRuleFilterEntity> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 所属专案id
     */
    @Schema(description = "所属专案id")
    private String caseId;
    /**
     * 过滤类型
     */
    @Schema(description = "过滤类型")
    @ExcelProperty(value = "过滤类型")
    private String filterType;
    /**
     * 表名
     */
    @Schema(description = "表名")
    @ExcelProperty(value = "表名")
    private String tableName;
    /**
     * 表的字段名
     */
    @Schema(description = "表的字段名")
    @ExcelProperty(value = "表的字段名")
    private String tableFieldName;
    /**
     * 条件符号，只有FULL_EQ和EQ两种*
     * {@link QueryMethodEnum}
     */
    @Schema(description = "条件符号，只有FULL_EQ和EQ两种")
    @ExcelProperty(value = "条件符号")
    private String symbol;
    /**
     * 值
     */
    @Schema(description = "值")
    @ExcelProperty(value = "值")
    private String val;
    /**
     * 备注
     */
    @Schema(description = "备注")
    @ExcelProperty(value = "备注")
    private String remarks;

    /**
     * 显示顺序
     */
    @OrderBy(asc = true)
    @Schema(description = "显示顺序")
    private Integer sort;

    /**
     * 分组id
     */
    @Schema(description = "分组id")
    private String groupId;

    /**
     * logic
     */
    @Schema(description = "逻辑")
    private String logic;

    /**
     * 所属专案名称
     */
    @Schema(description = "所属专案名称")
    @TableField(exist = false)
    private String caseName;

    public String getTableName() {
        if (ObjectUtil.isNull(this.tableName)) {
            return TreasureConstants.DEFAULT_TABLE_NAME;
        }
        return this.tableName;
    }

    public String getSymbol() {
        if (ObjectUtil.isNull(this.symbol)) {
            return QueryMethodEnum.FULL_EQ.getCode();
        }
        return this.symbol;
    }

}
