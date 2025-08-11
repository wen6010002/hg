package cn.szhg.smartbrain.modeling.entity.integrated;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 审单异常操作模型实体
 */
@Data
@TableName("abnormal_document_clue")
public class ImageExceptionOperateEntity extends BaseEntity {

    /** 报关单号 */
    @TableField(value = "entry_id")
    private String entryId;

    /** 申报企业代码 */
    @TableField(value = "agent_code")
    private String agentCode;

    /** 主体名称 */
    @TableField(value = "entity_name")
    private String entityName;

    /** 主体类型 */
    @TableField(value = "entity_type")
    private String entityType;

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 申报关区 */
    @TableField(value = "decl_port")
    private String declPort;

    /** 关员 */
    @TableField(value = "proc_er")
    private String procEr;

    /** 开始时间 */
    @TableField(value = "start_time")
    private String startTime;

    /** 结束时间 */
    @TableField(value = "end_time")
    private String endTime;

    /** 创建时间*/
    @TableField(value = "create_date")
    private String createDate;

    /** 查验人员*/
    @TableField(value = "problem_entity")
    private String problemEntity;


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

