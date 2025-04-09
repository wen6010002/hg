package cn.szhg.tduck.treasure.entity;

import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 数据宝典-对象对象 treasure_object
 *
 * @author tduck
 * @date 2023-10-18 15:20:49
 */
@Schema(description = "关纪通对象对象（未使用）")
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("treasure_object")
@Accessors(chain = true)
public class TreasureObjectEntity extends TreasureBaseEntity<TreasureObjectEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 分组id
     */
    @Schema(description = "分组id")
    private String groupingId;

    /**
     * 分组名称
     */
    @Schema(description = "分组名称")
    @TableField(exist = false)
    private String groupingName;

    /**
     * 所属专案id
     */
    @Schema(description = "所属专案id")
    @TableField(exist = false)
    private String caseId;

    /**
     * 所属专案名称
     */
    @Schema(description = "所属专案名称")
    @TableField(exist = false)
    private String caseName;

    /**
     * 对象名称
     */
    @Schema(description = "对象名称")
    private String objectName;

    /**
     * 对象类型（1:人员:2:机构）
     */
    @Schema(description = "对象类型（1:人员:2:机构）")
    private String objectType;

    /**
     * 对象编码
     */
    @Schema(description = "对象编码")
    private String objectCode;

    /**
     * 对象状态(0:正常;1:禁用)
     */
    @Schema(description = "对象状态(0:正常;1:禁用)")
    private String objectStatus;

    /**
     * 是否名称关联对象(0:否;1:是)
     */
    @Schema(description = "是否名称关联对象(0:否;1:是)")
    private String isNameRelated;

    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remarks;

    /**
     * 排序
     */
    @Schema(description = "排序")
    private Integer sort;

}
