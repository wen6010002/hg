package cn.szhg.smartbrain.modeling.entity.cross;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("e_prescription_clue")
public class CrossPrescriptionEntity extends BaseEntity {

    /** 提运单号 */
    @TableField(value = "bill_no")
    private String billNo;

    /** 物流企业代码 */
    @TableField(value = "logistics_code")
    private String logisticsCode;

    /** 物流企业名称 */
    @TableField(value = "logistics_name")
    private String logisticsName;

    /** 关区代码 */
    @TableField(value = "port_code")
    private String portCode;

    /** 关区名称 */
    @TableField(value = "port_code_cn")
    private String portCodeCn;

    /** 进出境日期 */
    @TableField(value = "i_e_date")
    private String iEDate;

    /** 运抵时间 */

    @TableField(value = "arrival_time")
    private String arrivalTime;

    /** 查验结束时间 */
    @TableField(value = "check_date")
    private String checkDate;

    /** 查验人员1*/
    @TableField(value = "operate_user_one")
    private String operateUserOne;

    /** 查验科室*/
    @TableField(value = "chk_dept_name")
    private String chkDeptName;


    /** 查验人员2 */
    @TableField(value = "operate_user_other")
    private String operateUserOther;

    /** 运输方式 */
    @TableField(value = "traf_mode")
    private String trafMode;

    /** 查验时长  */
    @TableField(value = "exam_minute")
    private Float examMinute;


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

