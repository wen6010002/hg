package cn.szhg.smartbrain.modeling.dto.check;


import com.baomidou.mybatisplus.annotation.TableField;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class GoodsFollowDeptRequestDto {

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 问题主体 */ @TableField(value = "entity_name")
    private String entityName;

    /** 问题主体类型 */
    @TableField(value = "entity_type")
    private String entityType;

    /** 线索id*/
    @TableField(value = "id")
    private String id;

    /** 开始时间 */
    @TableField(value = "start_time")
    private String startTime;

    /** 结束时间  */
    @TableField(value = "end_time")
    private String endTime;

    /** 归属海关 */
    @TableField(value = "customs_code")
    private String customsCode;


    /** 线索状态 */
    @TableField(value = "active")
    @NotNull(message = "线索状态不能为空")
    private Integer active;


    /** 连续跟科次数 */
    @TableField(value = "rcount")
    private Integer rcount;

}

