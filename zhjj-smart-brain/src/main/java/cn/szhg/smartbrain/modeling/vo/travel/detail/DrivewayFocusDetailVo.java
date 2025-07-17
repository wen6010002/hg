package cn.szhg.smartbrain.modeling.vo.travel.detail;


import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;

/**
 * 车道集中模型细节回参
 */
@Data
public class DrivewayFocusDetailVo implements Serializable {

    /** 旅检查验科室*/
    private String deptName;


    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;


    /** 科室查验次数 */
    private Integer deptChkCount;

    /** 个人查验次数 */
    private Integer personChkCount;

    /** 问题主体 */
    @TableField(value = "regulatory_object")
    private String license;


    /** 问题开始时间 */
    @TableField(value = "start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String startTime;

    /** 问题结束时间  */
    @TableField(value = "end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String endTime;

    /** 集中度 */
    @TableField(value = "concentration")
    private String concentration;


    /** 所属关区代码 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 车辆备案信息 */
    private String veFrom;

}

