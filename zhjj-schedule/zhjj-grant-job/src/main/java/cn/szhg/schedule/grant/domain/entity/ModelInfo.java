package cn.szhg.schedule.grant.domain.entity;

import com.alibaba.druid.sql.visitor.functions.Char;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class ModelInfo implements Serializable {
    private static final long serialVersionUID = 1L;


    @TableField(fill = FieldFill.INSERT)
    private String createBy;

    /**
     * 创建者 推荐为关号
     */
    @TableField(fill = FieldFill.INSERT)
    private String createName;

    /**
     * 更新者 推荐为关号
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateBy;

    /**
     * 主键  字符串，推荐为雪花算法
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private String modelCode;

    private String modelName;

    private Integer status;
//
//    private String explanation;
//
//    private LocalDateTime buildTime;
//
//    private String supervisionField;

    private Char delFlag;

    @TableField(exist = false)
    private String menuId;
}
