package cn.szhg.tduck.common.entity;

import cn.hutool.core.date.DatePattern;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import lombok.experimental.FieldNameConstants;

import java.io.Serial;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 实体类基类*
 *
 * @description: 实体类基类
 * @author: smalljop
 * @create: 2020-02-15 22:57
 **/
@Data
@FieldNameConstants
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(description = "基础实体类")
public class BaseEntity<T> extends Model {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 创建时间
     **/
    @Schema(title = "createTime", description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    protected LocalDateTime createTime;
    /**
     * 更新时间
     **/
    @Schema(title = "updateTime", description = "更新时间")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    protected LocalDateTime updateTime;
    /**
     * 主键  字符串，推荐为雪花算法
     */
    @Schema(title = "id", description = "主键字符串，推荐为雪花算法自动生成")
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 请求参数 排序相关 { orderByColumn：column，isAsc：ascending}
     */
    @Schema(title = "params", description = "请求参数,可以是排序相关 { orderByColumn：column，isAsc：ascending}，或者时间范围{createTimeStart:'2021-01-01',createTimeEnd:'2021-02-03'}等等")
    @TableField(exist = false)
    @JsonIgnore
    private Map<String, Object> params;

    @JsonIgnore
    public Map<String, Object> getParams() {
        if (params == null) {
            params = new HashMap<>(16);
        }
        return params;
    }

}
