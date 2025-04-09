package cn.szhg.tduck.treasure.entity;

import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 数据宝典-查询条件对象 treasure_rule_query
 *
 * @author tduck
 * @date 2023-12-05 09:30:38
 */
@Schema(description = "关纪通查询条件对象")
@Data
@TableName("treasure_rule_query")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class TreasureRuleQueryEntity extends TreasureBaseEntity<TreasureRuleQueryEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 查询条件保存名称
     */
    @Schema(description = "查询条件保存名称")
    private String name;
    /**
     * 查询条件json字符串
     */
    @Schema(description = "查询条件json字符串")
    private String rule;

    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remarks;

}
