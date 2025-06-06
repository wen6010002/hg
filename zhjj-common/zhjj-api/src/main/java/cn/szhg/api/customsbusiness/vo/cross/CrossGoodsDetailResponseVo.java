package cn.szhg.api.customsbusiness.vo.cross;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 跨境电商查验时效详情回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CrossGoodsDetailResponseVo implements Serializable {

    /** 清单号 */
    private String invtNo;

    /** 商品类型 */
    private String itemName;

    /** 商品名称 */
    private String goodsName;

    /** 商品细类 */
    private String goodsModel;

    /** 商品单价 */
    private String price;

    /** 商品总价 */
    private String totalPrice;

    /** 备注 */
    private String note;

}

