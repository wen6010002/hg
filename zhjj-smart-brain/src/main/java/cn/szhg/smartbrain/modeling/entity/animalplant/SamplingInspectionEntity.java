package cn.szhg.smartbrain.modeling.entity.animalplant;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 动植物取样送检模型实体
 */
@Data
@TableName("animal_plant_sampling_clue")
public class SamplingInspectionEntity extends BaseEntity {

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

    /** 查验人 */
    @TableField(value = "check_person")
    private String checkPerson;

    /** 主体名称 */
    @TableField(value = "entity_name")
    private String entityName;

    /** 主体类型 */
    @TableField(value = "entity_type")
    private String entityType;

    /** 任务单总览 */
    @TableField(value = "ins_total")
    private Integer insTotal;

    /** 查获次数 */
    @TableField(value = "caught_ins_total")
    private Integer caughtInsTotal;

    /** 非指令取样送检量 */
    @TableField(value = "not_samp_ins_total")
    private Integer notSampInsTotal;

    /** 查获率*/
    @TableField(value = "caught_ratio")
    private Double caughtRatio;

    /** 非指令取样查获率*/
    @TableField(value = "not_sample_ratio")
    private Double notSampleRatio;

    /** 整体平均非取样送检率*/
    @TableField(value = "all_not_sample_ratio")
    private Double allNotSampleRatio;

    /** 偏差值*/
    @TableField(value = "difference")
    private Double difference;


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

