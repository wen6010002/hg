package cn.szhg.tduck.treasure.entity;


import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Schema(description = "关纪通-条件对象分组")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@TableName("treasure_condition_group")
public class TreasureConditionGroupEntity extends TreasureBaseEntity<TreasureConditionGroupEntity> {


    /**
     * 条件名称
     */
    @Schema(description = "条件名称")
    private String dictName;


    /**
     * 条件值
     */
    @Schema(description = "条件值")
    private String dictValue;


    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remarks;

    /**
     * 状态
     */
    @Schema(description = "状态")
    private String status;


    /**
     * 日期控制状态
     */
    @Schema(description = "日期控制状态")
    private String timeStatus;


    /**
     * 排序参数
     */

    @Schema(description = "排序参数")
    private Integer dictSort;


    /**
     * 排序参数
     */

    @Schema(description = "排序参数")
    @TableField(exist = false)
    private List<TreasureConditionEntity> children;

}
