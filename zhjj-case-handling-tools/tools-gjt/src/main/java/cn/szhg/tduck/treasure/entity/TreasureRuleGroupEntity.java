package cn.szhg.tduck.treasure.entity;


import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Schema(description = "关纪通-过滤规则组对象")
@Data
@TableName("treasure_rule_group")
@Accessors(chain = true)
@ExcelIgnoreUnannotated
@EqualsAndHashCode(callSuper = false)
public class TreasureRuleGroupEntity extends TreasureBaseEntity<TreasureRuleGroupEntity> {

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
     * 备注
     */
    @Schema(description = "备注")
    @ExcelProperty(value = "备注")
    private String groupRemarks;

    /**
     * 分组名称
     */
    @Schema(description = "分组名称")
    @ExcelProperty(value = "分组名称")
    private String groupName;


    /**
     * 合并状态
     */
    @Schema(description = "是否是合并组status")
    @ExcelProperty(value = "是否是合并组")
    @TableField(value = "status")
    private String groupStatus;



    @Schema(description = "备注区域")
    @ExcelProperty(value = "备注区域")
    private String remarks;

    /**
     * logic
     */
    @Schema(description = "逻辑")
    @TableField(value = "logic")
    private String logic;

}
