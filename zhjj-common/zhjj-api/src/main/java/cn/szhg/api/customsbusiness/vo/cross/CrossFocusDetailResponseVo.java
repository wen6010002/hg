package cn.szhg.api.customsbusiness.vo.cross;


import cn.szhg.api.customsbusiness.vo.check.FreightInspectionVo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 跨境电商查验集中度详情回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CrossFocusDetailResponseVo extends FreightInspectionVo implements Cloneable,Serializable{

    /** 提运单号 */
    private String billNo;

    /** 关区 */
    private String customsCode;

    /** 进出境标志 */
    private String flag;

    /** 电商企业代码 */
    private String ebcCode;

    /** 电商企业 */
    private String ebcName;

    /** 物流企业代码 */
    private String logisticsCode;

    /** 物流企业 */
    private String logisticsName;

    /** 查验人员1 */
    private String ChkPersonFirst;

    /** 查验人员2 */
    private String ChkPersonSecond;

    /** 查验时间 */
    private String checkDate;

    /** 查验结果 */
    private String checkResult;

    /** 查验科室 */
    private String deptName;

    /** 查验记录 */
    private String notes;

    /** 清单号 */
    private String invtNo;

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

