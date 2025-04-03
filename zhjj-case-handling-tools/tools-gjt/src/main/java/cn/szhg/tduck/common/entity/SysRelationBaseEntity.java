package cn.szhg.tduck.common.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import lombok.experimental.FieldNameConstants;

import java.io.Serializable;

/**
 * 系统关系对象基础类
 *
 * @author smalljop
 */
@Data
@FieldNameConstants
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(description = "系统关系对象基础类")
public class SysRelationBaseEntity<T> extends BaseEntity<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 创建者id
     */
    @Schema(title = "createBy", description = "创建者id")
    @TableField(fill = FieldFill.INSERT)
    private String createBy;

    /**
     * 更新者id
     */
    @Schema(description = "更新者id")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateBy;

    /**
     * 搜索值
     */
    @Schema(description = "搜索值")
    @TableField(exist = false)
    private String searchValue;

}
