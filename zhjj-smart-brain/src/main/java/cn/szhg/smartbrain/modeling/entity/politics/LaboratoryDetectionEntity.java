package cn.szhg.smartbrain.modeling.entity.politics;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 出口管制实验室检测详情实体
 */
@Data
@TableName("laboratory_detection_clue")
public class LaboratoryDetectionEntity extends BaseEntity {

    /** 报关单号 */
    @TableField(value = "entry_id")
    private String entryId;

    /** 查验任务单号 */
    @TableField(value = "inspection_record_no")
    private String inspectionRecordNo;

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 商品名称 */
    @TableField(value = "genral_name")
    private String genralName;

    /** 贸易国 */
    @TableField(value = "trade_country_cn")
    private String tradeCountryCn;

    /** 所属部门 */
    @TableField(value = "inspect_dept_name")
    private String inspectDeptName;

    /** 申报日期 */
    @TableField(value = "d_date")
    private String dDate;

    /** 检测人 */
    @TableField(value = "create_by_name")
    private String createByName;

    /** 检测机构 */
    @TableField(value = "test_org_name")
    private String testOrgName;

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

