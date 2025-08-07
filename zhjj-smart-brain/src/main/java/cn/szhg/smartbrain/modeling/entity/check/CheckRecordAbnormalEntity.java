package cn.szhg.smartbrain.modeling.entity.check;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 查验记录异常模型实体
 */
@Data
@TableName("check_record_abnormal_clue")
public class CheckRecordAbnormalEntity extends BaseEntity {


    /** 报关单号*/
    @TableField(value = "entry_id")
    private String entryId;


    /** 查验任务单号 */
    @TableField(value = "inspection_record_no")
    private String inspectionRecordNo;

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 查验科室*/
    @TableField(value = "man_chk_dept_name")
    private String manChkDeptName;


    /** 查验人员1 */
    @TableField(value = "man_chk_person1")
    private String manChkPerson1;

    /** 查验人员2 */
    @TableField(value = "man_chk_person2")
    private String manChkPerson2;

    /** 审批科长*/
    @TableField(value = "chief")
    private String chief;


    /** 查验开始时间 */
    @TableField(value = "man_chk_time_start")
    private LocalDateTime manChkTimeStart;

    /** 查验结束时间 */
    @TableField(value = "man_chk_time_end")
    private LocalDateTime manChkTimeEnd;



    /** 所属关区代码 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 所属关区中文 */
    @TableField(value = "customs_name")
    private String customsName;

    /** 处理人*/
    @TableField(value = "operator")
    private String operator;

    /** 线索状态 */
    @TableField(value = "active")
    private Integer active;
}
