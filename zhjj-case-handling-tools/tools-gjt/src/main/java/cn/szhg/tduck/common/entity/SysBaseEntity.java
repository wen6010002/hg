package cn.szhg.tduck.common.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import lombok.experimental.FieldNameConstants;

import java.io.Serial;
import java.io.Serializable;

/**
 * 系统Entity基类
 *
 * @author smalljop
 */
@Data
@FieldNameConstants
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(description = "系统实体类")
public class SysBaseEntity<T> extends BaseEntity<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 乐观锁 注解开启
     */
    @Schema(description = "乐观锁，注解开启")
    @TableField(fill = FieldFill.INSERT)
    @Version
    Integer version;
    /**
     * 创建者id
     */
    @Schema(description = "创建者id")
    @TableField(fill = FieldFill.INSERT)
    private String createBy;


    /**
     * 删除标志（0:存在未删除;1:已删除） 这里 删除了@TableLogic 不需要使用逻辑删除全部使用物理删除
     */
    @Schema(description = "删除标志（0:存在未删除;1:已删除）")
    @TableField(fill = FieldFill.INSERT)
    private Integer delFlag;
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
