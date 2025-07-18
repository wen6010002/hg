package cn.szhg.smartbrain.modeling.entity.politics;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 出口管制许可证监督模型实体
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("licence_supervision_clue")
public class LicenceSupervisionEntity extends BaseEntity {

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
    @TableField(value = "g_name")
    private String gName;

    /** 经营单位 */
    @TableField(value = "trade_name")
    private String tradeName;

    /** 贸易国 */
    @TableField(value = "trade_country_cn")
    private String tradeCountryCn;

    /** 许可证编号 */
    @TableField(value = "license_no_clean")
    private String licenseNoClean;

    /** 进出境日期 */
    @TableField(value = "i_e_date")
    private String iEDate;

    /** 许可证备案标识 */
    @TableField(value = "check_mark")
    private String checkMark;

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

