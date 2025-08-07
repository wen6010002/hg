package cn.szhg.smartbrain.modeling.entity.animalplant;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 动植检查验时效分析模型实体
 */
@Data
@TableName("animal_plant_prescription_clue")
public class PrescriptionInspectionEntity extends BaseEntity {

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

    /** 查验任务单数量 */
    @TableField(value = "record_total")
    private Integer recordTotal;

    /** 非取样送检平均查验时长 */
    @TableField(value = "non_sample_average")
    private Integer nonSampleAverage;

    /** 非取样送检整体平均查验时长 */
    @TableField(value = "non_all_sample_average")
    private Integer nonAllSampleAverage;

    /** 非取样送检查验任务单数量 */
    @TableField(value = "non_sample_record_total")
    private Integer nonSampleRecordTotal;

    /** 平均查验时长*/
    @TableField(value = "average_duration")
    private Double averageDuration;

    /** 非取样送检查验时长比*/
    @TableField(value = "non_sample_ratio")
    private Double nonSampleRatio;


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

