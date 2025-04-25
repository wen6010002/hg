package cn.szhg.smartbrain.modeling.entity.check;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("goods_shift_clue")
public class GoodsShiftEntity extends BaseEntity {


    /** 监管企业类型 */
    @TableField(value = "entity_type")
    private String entityType;

    /** 监管企业编号 */
    @TableField(value = "entity_code")
    private String entityCode;

    /** 监管企业*/
    @TableField(value = "entity_name")
    private String entityName;


    /** 关员代码*/
    @TableField(value = "person_code")
    private String personCode;



    /** 关员名称 */
    @TableField(value = "person_name")
    private String personName;

    /** 关员 */
    @TableField(value = "person")
    private String person;

    /** 职位变更日期*/
    @TableField(value = "change_date")
    private String changeDate;


    /** 旧职位*/
    @TableField(value = "old_unit_post")
    private String oldUnitPost;


    /** 当前职位*/
    @TableField(value = "unit_post")
    private String unitPost;


    /** 开始月份*/
    @TableField(value = "start_month")
    private String startMonth;


    /** 结束月份 */
    @TableField(value = "end_month")
    private String endMonth;

    /** 前口岸代码 */
    @TableField(value = "old_customs_code")
    private String oldCustomsCode;

    /** 前口岸中文*/
    @TableField(value = "old_customs_name")
    private String oldCustomsName;


    /** 所属关区代码 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 所属关区中文 */
    @TableField(value = "customs_name")
    private String customsName;

    /** 处理人*/
    @TableField(value = "operator")
    private String operator;

    /** 线索状态 */
    @TableField(value = "active")
    private Integer active;
}


