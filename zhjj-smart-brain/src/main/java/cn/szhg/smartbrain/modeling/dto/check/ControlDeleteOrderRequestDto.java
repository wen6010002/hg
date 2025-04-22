package cn.szhg.smartbrain.modeling.dto.check;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

@Data
public class ControlDeleteOrderRequestDto {

    /** 线索号*/
    @TableField(value = "id")
    private String id;

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;


    /** 操作开始时间 */
    @TableField(value = "start_time")
    private String startTime;

    /** 操作结束时间  */
    @TableField(value = "end_time")
    private String endTime;

    /** 操作人*/
    private String handelUserName;

    /** 所属关区代码 */
    @TableField(value = "customs_code")
    private String customsCode;


    /** 线索状态 */
    @TableField(value = "active")
    private Integer active;
}

