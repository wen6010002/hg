package cn.szhg.smartbrain.modeling.vo.cross;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 电商查验时效分析模型回参
 */
@Data
public class CrossPrescriptionVo extends ModelHomeVo {

    /** 提运单号 */
    @TableField(value = "bill_no")
    private String billNo;


    /** 物流企业名称 */
    @TableField(value = "logistics_name")
    private String logisticsName;


    /** 运抵时间 */
    @TableField(value = "arrival_time")
    private String arrivalTime;

    /** 查验结束时间 */
    @TableField(value = "check_date")
    private String checkDate;

    /** 查验人员1*/
    @TableField(value = "operate_user_one")
    private String operateUserOne;


    /** 查验人员2 */
    @TableField(value = "operate_user_other")
    private String operateUserOther;

    /** 查验科室*/
    @TableField(value = "chk_dept_name")
    private String chkDeptName;


    /** 运输方式 */
    @TableField(value = "traf_mode")
    private String trafMode;

    /** 查验时长  */
    @TableField(value = "exam_minute")
    private Float examMinute;

}

