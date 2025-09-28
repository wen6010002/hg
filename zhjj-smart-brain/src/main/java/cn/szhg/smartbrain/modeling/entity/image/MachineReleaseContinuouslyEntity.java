package cn.szhg.smartbrain.modeling.entity.image;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;


/**
 * 机检连续直放模型实体
 */
@Data
@TableName("machine_release_continuously_clue")
public class MachineReleaseContinuouslyEntity extends BaseEntity {

    /** 实体编码 */
    @TableField(value = "entity_code")
    private String entityCode;

    /** 关员编号*/
    @TableField(value = "person_id")
    private String personId;


    /** 问题主体 */
    @TableField(value = "entity_name")
    private String entityName;

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String flag;


    /** 主体类型 */
    @TableField(value = "entity_type")
    private String entityType;


    /** 关员名称 */
    @TableField(value = "person_name")
    private String personName;

    /** 关员类型*/
    @TableField(value = "person_type")
    private String personType;


    /** 连续直放次数 */
    @TableField(value = "follow_count")
    private String followCount;


    /** 问题开始时间 */
    @TableField(value = "start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String startTime;

    /** 问题结束时间  */
    @TableField(value = "end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String endTime;

    /** 连续天数*/
    @TableField(value = "diff_days")
    private String diffDays;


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

