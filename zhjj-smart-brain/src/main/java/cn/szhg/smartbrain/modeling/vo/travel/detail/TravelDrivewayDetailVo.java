package cn.szhg.smartbrain.modeling.vo.travel.detail;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 小车道跟科模型详细回参
 */
@Data
public class TravelDrivewayDetailVo {


    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 车牌 */
    private String license;

    /** 科室 */
    private String deptName;


    /** 问题开始时间 */
    @TableField(value = "start_time")
    private String startTime;

    /** 问题结束时间  */
    @TableField(value = "end_time")
    private String endTime;


    /** 归属海关 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 连续跟科次数 */
    private Integer rCount;


    /** 车辆备案信息 */
    private String veFrom;

}

