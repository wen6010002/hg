package cn.szhg.tduck.treasure.entity;

import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;

/**
 * 数据宝典-专案对象 treasure_case
 *
 * @author tduck
 * @date 2023-10-18 15:20:48
 */
@Schema(description = "关纪通专案对象")
@Data
@TableName("treasure_case")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class TreasureCaseEntity extends TreasureBaseEntity<TreasureCaseEntity> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 专案名称
     */
    @Schema(description = "专案名称")
    private String caseName;

    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remarks;

}
