package cn.szhg.tduck.treasure.entity;

import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 人员关系对象 treasure_relation
 *
 * @author tduck
 * @date 2024-02-05 14:18:58
 */
@Schema(description = "关纪通人员关系对象")
@Data
@TableName("treasure_relation")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class TreasureRelationEntity extends TreasureBaseEntity<TreasureRelationEntity> {

    private static final long serialVersionUID = 1L;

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
     * 关系名称
     */
    @Schema(description = "关系名称")
    private String relation;
    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remarks;
    /**
     * 所属专案id
     */
    @Schema(description = "所属专案id")
    private String caseId;

}
