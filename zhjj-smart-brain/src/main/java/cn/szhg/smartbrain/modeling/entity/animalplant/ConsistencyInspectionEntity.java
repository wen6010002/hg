package cn.szhg.smartbrain.modeling.entity.animalplant;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("animal_plant_inspection_clue")
public class ConsistencyInspectionEntity extends BaseEntity {

    /** 商品编码 */
    @TableField(value = "code_ts")
    private String codeTs;

    /** 商品名称 */
    @TableField(value = "code_name")
    private String codeName;

    /** 产销国 */
    @TableField(value = "country_cn")
    private String countryCn;

    /** 查验科室 */
    @TableField(value = "check_dept_name")
    private String checkDeptName;

    /** 运输方式 */
    @TableField(value = "traf_mode_cn")
    private String trafModeCn;

    /** 监督单位类型 */
    @TableField(value = "supervisory_type")
    private String supervisoryType;

    /** 监督单位 */
    @TableField(value = "supervisory_object")
    private String supervisoryObject;

    /** 主体名称 */
    @TableField(value = "entity_name")
    private String entityName;

    /** 主体类型 */
    @TableField(value = "entity_type")
    private String entityType;

    /** 主体任务单总览 */
    @TableField(value = "record_total")
    private Integer recordTotal;

    /** 主体查获次数 */
    @TableField(value = "caught_record_total")
    private Integer caughtRecordTotal;

    /** 检疫查获率 */
    @TableField(value = "quarantine_seizure_rate")
    private Integer quarantineSeizureRate;

    /** 查验任务单总数*/
    @TableField(value = "record_all_total")
    private Integer recordAllTotal;

    /** 查获的查验任务单总数*/
    @TableField(value = "caught_record_all_total")
    private Double caughtRecordAllTotal;

    /** 平均检疫查获率*/
    @TableField(value = "quarantine_average")
    private Double quarantineAverage;

    /** 均差值*/
    @TableField(value = "difference")
    private Double difference;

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

