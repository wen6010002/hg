package cn.szhg.tduck.common.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import lombok.experimental.FieldNameConstants;

import java.io.Serial;
import java.io.Serializable;

/**
 * Entity基类
 *
 * @author smalljop
 */
@Data
@FieldNameConstants
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(description = "系统实体类")
public class TreasureBaseEntity<T> extends SysBaseEntity<T> implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
}
