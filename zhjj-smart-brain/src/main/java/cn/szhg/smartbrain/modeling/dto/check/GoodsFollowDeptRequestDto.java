package cn.szhg.smartbrain.modeling.dto.check;


import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.Map;


@Data
public class GoodsFollowDeptRequestDto {

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 问题主体 */ @TableField(value = "regulatory_object")
    private String regulatoryObject;

    /** 问题主体类型 */
    @TableField(value = "regulatory_object_type")
    private String regulatoryObjectType;

    /** 线索id*/
    @TableField(value = "id")
    private String id;

    /** 开始时间 */
    @TableField(value = "start_time")
    private LocalDate startTime;

    /** 结束时间  */
    @TableField(value = "end_time")
    private LocalDate endTime;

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
    @NotNull(message = "线索状态不能为空")
    private Integer active;


    /** 连续跟科次数 */
    @TableField(value = "rcount")
    private String rcount;


    @TableField(exist = false)
    @JsonIgnore
    private Map<String, Object> params;

}

