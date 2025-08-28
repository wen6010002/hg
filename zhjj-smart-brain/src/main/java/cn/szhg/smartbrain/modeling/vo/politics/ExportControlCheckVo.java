package cn.szhg.smartbrain.modeling.vo.politics;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 出口管制查验监督详情页出参
 */
@Data
public class ExportControlCheckVo extends ModelHomeVo {

    /** 报关单号 */
    @TableField(value = "entry_id")
    private String entryId;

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

}

