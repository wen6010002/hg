package cn.szhg.smartbrain.modeling.dto.tariff;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class GoodDiffPriceRequestDto {

    /** 报关单号*/
    private String entryId;


    /** 审单人*/
    private String personName;


    /** 经营单位*/
    private String companyName;

    /** 商品名称*/
    private String goodsName;

    /** 所属关区代码 */
    private String customsCode;

    /** 线索状态 */
    @NotNull(message = "线索状态不能为空")
    private Integer active;
}

