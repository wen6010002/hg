package cn.szhg.smartbrain.modeling.entity.image;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 审像退改实体
 */
@Data
@TableName("machine_revert_clue")
public class MachineRevertEntity extends BaseEntity {

    /** 审核人员 */
    @TableField(value = "check_chief_code")
    private String checkChiefCode;

    /** 问题日期*/
    @TableField(value = "problem_time")
    private String problemTime;


    /** 问题主体 */
    @TableField(value = "entity_name")
    private String entityName;


    /** 主体类型 */
    @TableField(value = "entity_type")
    private String entityType;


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

