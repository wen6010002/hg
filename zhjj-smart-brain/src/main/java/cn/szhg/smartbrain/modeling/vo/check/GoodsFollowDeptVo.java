package cn.szhg.smartbrain.modeling.vo.check;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;



@Data
public class GoodsFollowDeptVo {

    /** 线索号*/
    @TableField(value = "id")
    private String id;


    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 问题主体类型 */
    @TableField(value = "regulatory_object_type")
    private String regulatoryObjectType;



    /** 问题开始时间 */
    @TableField(value = "start_time")
    private String startTime;

    /** 问题结束时间  */
    @TableField(value = "end_time")
    private String endTime;


    /** 问题主体中文 */
    @TableField(value = "regulatory_object_name")
    private String regulatoryObjectName;

    /** 监管主体中文 */
    @TableField(value = "supervisory_object_name")
    private String supervisoryObjectName;

    /** 归属海关 */
    @TableField(value = "customs_code")
    private String customsCode;


    /** 线索状态 */
    @TableField(value = "active")
    private String active;

    /** 连续跟科次数 */
    @TableField(value = "rcount")
    private String rCount;


}

