package cn.szhg.api.customsbusiness.vo.check;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 实验室信息统一回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckDetailLabVo implements Serializable {

    /** 业务类型 */
    private String serviceType;

    /** 样品名称 */
    private String genralName;

    /** 检验部门 */
    private String deptName;

    /** 检测机构 */
    private String testName;

    /** 贸易方式 */
    private String connectName;

    /** 查验结果 */
    private String judgeName;

    /** 业务完成时间 */
    private String completeTime;

}

