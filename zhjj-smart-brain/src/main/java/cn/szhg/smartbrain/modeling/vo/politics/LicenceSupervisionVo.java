package cn.szhg.smartbrain.modeling.vo.politics;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 出口管制许可证监督模型列表页出参
 */
@Data
public class LicenceSupervisionVo extends ModelHomeVo {

    /** 报关单号 */
    @TableField(value = "entry_id")
    private String entryId;

    /** 商品名称 */
    @TableField(value = "g_name")
    private String goodsName;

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


}

