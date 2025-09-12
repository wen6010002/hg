package cn.szhg.smartbrain.modeling.vo.animalplant;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 动植检查验时效分析模型出参
 */
@Data
public class PrescriptionInspectionVo extends ModelHomeVo {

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

    /** 监管对象主体类型 */
    private String personType;

    /** 监管主体中文拼接 */
    private String personName;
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

    /** 非取样送检查验时长比*/
    @TableField(value = "non_sample_ratio")
    private Double nonSampleRatio;

}

