package cn.szhg.smartbrain.modeling.entity.politics;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 出口管制商品监督模型实体
 */
@Data
@TableName("prohibit_restrict_goods_clue")
public class ProhibitedRestrictedGoodsEntity extends BaseEntity {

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

    /** 贸易国 */
    @TableField(value = "trade_country_cn")
    private String tradeCountryCn;

    /** 商品规格 */
    @TableField(value = "g_model")
    private String gModel;

    /** 申报日期 */
    @TableField(value = "d_date")
    private String dDate;

    /** 贸易方式 */
    @TableField(value = "trade_mode_cn")
    private String tradeModeCn;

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

