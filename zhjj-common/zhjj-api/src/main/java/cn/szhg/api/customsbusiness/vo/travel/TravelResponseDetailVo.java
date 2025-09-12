package cn.szhg.api.customsbusiness.vo.travel;


import cn.szhg.api.customsbusiness.vo.check.FreightInspectionVo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 旅检查验通用实体
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TravelResponseDetailVo extends FreightInspectionVo implements Cloneable,Serializable {

    /** 车牌 */
    private String licence;

    /** 当班科室 */
    private String dutyDept;

    /** 查验科室 */
    private String travelChkDeptName;

    /** 查验结果 */
    private String inspectionResult;

    /** 处理意见 */
    private String opinion;

    /** 查验单号 */
    private String inspectionInfoNo;

    /** 查验记录 */
    private String inspectionRecord;

    /** 进出境日期 */
    private String iETime;

    /** 查验人员1 */
    private String inspectionUserFirst;

    /** 查验人员2 */
    private String inspectionUserSecond;

    /** 审批科长 */
    private String chief;

    /** 中控时间 */
    private String hitTime;

    /** 派单时间 */
    private String assignTime;

    /** 机检结果 */
    private String machineResult;

    /** 机检图像编号 */
    private String machineNo;

    /** 机检说明 */
    private String machineDesc;

    /** 关区 */
    private String customsCode;



    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}


