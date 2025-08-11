package cn.szhg.smartbrain.modeling.vo.inspect;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import lombok.Data;

/**
 * 稽查异常操作模型回参
 */
@Data
public class CheckExceptionOperateVo extends ModelHomeVo {

    /** 稽查企业名称 */
    private String companyName;

    /** 稽查企业编号 */
    private String companyNo;

    /** 稽查开始日期 */
    private String beginJobTime;

    /** 稽查科室 */
    private String handleDept;

    /** 稽查人员 */
    private String handlePersonName;

    /** 风险类型*/
    private String riskType;

}

