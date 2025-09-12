package cn.szhg.smartbrain.modeling.vo.animalplant;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 动植检查验能力一致性模型回参
 */
@Data
public class ConsistencyInspectionVo extends ModelHomeVo {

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

    /** 主体类型 */
    @TableField(value = "entity_type")
    private String entityType;

    /** 监管对象主体类型 */
    private String personType;

    /** 监管主体中文拼接 */
    private String personName;

    /** 主体名称 */
    @TableField(value = "entity_name")
    private String entityName;

    /** 问题时间*/
    @TableField(value = "problem_time")
    private String problemTime;


    /** 主体任务单总览 */
    @TableField(value = "record_total")
    private Integer recordTotal;

    /** 检疫查获率 */
    @TableField(value = "quarantine_seizure_rate")
    private Integer quarantineSeizureRate;

    /** 平均检疫查获率*/
    @TableField(value = "quarantine_average")
    private Double quarantineAverage;

    /** 均差值*/
    @TableField(value = "difference")
    private Double difference;
}

