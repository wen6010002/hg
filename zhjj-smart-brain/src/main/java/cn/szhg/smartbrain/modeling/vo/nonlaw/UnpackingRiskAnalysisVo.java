package cn.szhg.smartbrain.modeling.vo.nonlaw;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 拆包风险分析模型出参
 */
@Data
public class UnpackingRiskAnalysisVo extends ModelHomeVo {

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

}

