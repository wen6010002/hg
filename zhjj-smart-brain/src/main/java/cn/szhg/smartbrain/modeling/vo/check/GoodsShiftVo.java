package cn.szhg.smartbrain.modeling.vo.check;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;

/**
 * 通关漂移模型回参
 */
@Data
public class GoodsShiftVo implements Serializable {

    /** 线索号 */
    @TableField(value = "id")
    private String id;

    /** 创建时间 */
    @TableField(value = "create_time")
    private String createTime;

    /** 监管企业类型 */
    @TableField(value = "entity_type")
    private String entityType;

    /** 派单人关号*/
    @TableField(value = "entity_name")
    private String entityName;

    /** 关员 */
    @TableField(value = "person")
    private String person;


    /** 问题月份*/
    @TableField(value = "problem_month")
    private String problemMonth;


    /** 前口岸代码 */
    @TableField(value = "old_customs_code")
    private String oldCustomsCode;


    /** 所属关区代码 */
    @TableField(value = "customs_code")
    private String customsCode;


    /** 处理人*/
    @TableField(value = "operator")
    private String operator;

    /** 线索状态 */
    @TableField(value = "active")
    private Integer active;
}


