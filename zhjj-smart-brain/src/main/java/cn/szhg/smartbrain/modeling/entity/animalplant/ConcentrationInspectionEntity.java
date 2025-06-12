package cn.szhg.smartbrain.modeling.entity.animalplant;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("animal_plant_concentration_clue")
public class ConcentrationInspectionEntity extends BaseEntity {

    /** 商品编码 */
    @TableField(value = "code_ts")
    private String codeTs;

    /** 商品名称 */
    @TableField(value = "code_name")
    private String codeName;

    /** 产销国 */
    @TableField(value = "country_cn")
    private String countryCn;

    /** 连续跟科天数 */
    @TableField(value = "continuous_days")
    private Integer continuousDays;


    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 当班科室 */
    @TableField(value = "duty_dept")
    private String dutyDept;

    /** 主体名称 */
    @TableField(value = "entity_name")
    private String entityName;

    /** 主体类型 */
    @TableField(value = "entity_type")
    private String entityType;


    /** 问题开始时间 */
    @TableField(value = "start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String startTime;

    /** 问题结束时间  */
    @TableField(value = "end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String endTime;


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

