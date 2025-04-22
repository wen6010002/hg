package cn.szhg.smartbrain.modeling.vo.check;


import com.baomidou.mybatisplus.annotation.TableField;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class HitNotCheckVo {

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 查验任务单号 */
    @TableField(value = "inspection_record_no")
    private String inspectionRecordNo;

    /** 创建时间 */
    @TableField(value = "start_time")
    private String createTime;

    /** 线索id*/
    @TableField(value = "id")
    private String id;

    /** 派单时间*/
    @TableField(value = "assign_time")
    private String assignTime;

    /** 查验任务单创建时间*/
    @TableField(value = "cf_create_time")
    private String cfCreateTime;

    /** 归属海关 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 处理人*/
    @TableField(value = "operator")
    private String operator;

    /** 线索状态 */
    @TableField(value = "active")
    @NotNull(message = "线索状态不能为空")
    private Integer active;
}

