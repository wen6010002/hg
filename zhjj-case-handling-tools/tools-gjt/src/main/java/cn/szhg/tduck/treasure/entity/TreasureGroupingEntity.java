package cn.szhg.tduck.treasure.entity;

import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * 数据宝典-分组对象 treasure_grouping
 *
 * @author tduck
 * @date 2023-10-18 15:20:49
 */
@Schema(description = "关纪通分组对象（未使用）")
@Data
@TableName("treasure_grouping")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class TreasureGroupingEntity extends TreasureBaseEntity<TreasureGroupingEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 分组名称
     */
    @Schema(description = "分组名称")
    private String groupingName;

    /**
     * 所属专案id
     */
    @Schema(description = "所属专案id")
    private String caseId;

    /**
     * 所属专案名称
     */
    @Schema(description = "所属专案名称")
    @TableField(exist = false)
    private String caseName;

    /**
     * 是否显示照片
     */
    @Schema(description = "是否显示照片")
    private String isShowPicture;

    /**
     * 排序
     */
    @Schema(description = "排序")
    private Integer sort;

    /**
     * 所属对象列表
     */
    @Schema(description = "所属对象列表")
    @TableField(exist = false)
    private List<TreasureObjectEntity> objectList;

}
