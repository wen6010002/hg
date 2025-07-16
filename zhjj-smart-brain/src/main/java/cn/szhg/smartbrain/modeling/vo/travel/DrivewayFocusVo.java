package cn.szhg.smartbrain.modeling.vo.travel;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**'
 * 车道集中查验模型回参
 */
@Data
public class DrivewayFocusVo extends ModelHomeVo {

    /** 旅检查验科室 */
    @TableField(value = "department_name")
    private String departmentName;


    /** 科室查验次数 */
    @TableField(value = "rcount_check")
    private Integer rcountCheck;

    /** 科室查获次数 */
    @TableField(value = "rcount_catch")
    private Integer rcountCatch;

    /** 个人查验次数 */
    @TableField(value = "rscount_check")
    private Integer rscountCheck;

    /** 个人查获次数 */
    @TableField(value = "rscount_catch")
    private Integer rscountCatch;

    /** 问题主体中文 */
    private String entityName;

    /** 监管主体中文拼接 */
    private String personName;

    /** 问题开始时间 */
    @TableField(value = "problem_time")
    private String problemTime;


    /** 集中度 */
    @TableField(value = "concentration")
    private String concentration;

    /** 能力偏差值 */
    @TableField(value = "deviation")
    private String deviation;

    /** 风险类型*/
    @TableField(value = "risk_type")
    private String riskType;


    /** 所属关区代码 */
    @TableField(value = "customs_code")
    private String customsCode;

}

