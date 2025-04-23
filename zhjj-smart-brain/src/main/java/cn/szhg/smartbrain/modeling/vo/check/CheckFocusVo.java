package cn.szhg.smartbrain.modeling.vo.check;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.time.LocalDateTime;


@Data
public class CheckFocusVo extends ModelHomeVo {

    /** 派单科室 */
    @TableField(value = "assign_dept_name")
    private String assignDeptName;

    /** 运输方式*/
    @TableField(value = "traf_mode_cn")
    private String trafModeCn;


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

    /** 问题主体类型 */
    private String entityType;

    /** 问题主体中文 */
    private String entityName;

    /** 监管对象主体类型 */
    private String personType;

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

