package cn.szhg.smartbrain.modeling.vo.check;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;



@Data
public class ControlDeleteOrderVo{

    /** 创建时间*/
    @TableField(value = "create_time")
    private String createTime;


    /** 线索号 */
    @TableField(value = "id")
    private String id;

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;


    /** 申报企业*/
    @TableField(value = "agent_name")
    private String agentName;

    /** 经营企业 */
    @TableField(value = "trade_name")
    private String tradeName;

    /** 解控时间*/
    @TableField(value = "release_time")
    private String releaseTime;


    /** 操作时间*/
    @TableField(value = "op_time")
    private String opTime;


    /** 操作人*/
    private String handelUserName;

    /** 任务单创建时间*/
    @TableField(value = "cf_create_time")
    private String cfCreateTime;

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

