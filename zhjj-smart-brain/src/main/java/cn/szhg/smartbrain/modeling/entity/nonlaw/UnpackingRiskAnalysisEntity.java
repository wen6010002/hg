package cn.szhg.smartbrain.modeling.entity.nonlaw;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 拆包风险分析模型实体
 */
@Data
@TableName("unpacking_risk_analysis_model_clue")
public class UnpackingRiskAnalysisEntity extends BaseEntity {

    /** 中标企业 */
    @TableField(value = "bid_company")
    private String bidCompany;

    /** 风险类型（部门或人） */
    @TableField(value = "risk_type")
    private String riskType;

    /** 风险部门/风险人 */
    @TableField(value = "risk_department")
    private String riskDepartment;

    /** 风险采购次数 */
    @TableField(value = "number_of_procurement")
    private String numberOfProcurement;

    /** 风险时间段 */
    @TableField(value = "time_period")
    private String timePeriod;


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

