package cn.szhg.api.customsbusiness.vo.check;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 申报统一回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckDetailGoodsVo implements Serializable {

    /** 商品序号 */
    private String goodsNo;

    /** 商品编码 */
    private String goodsCode;

    /** 商品名称 */
    private String goodsName;

    /** 商品规格 */
    private String goodsModel;

    /** 申报单价 */
    private String declPrice;

    /** 申报数量 */
    private String declNum;

    /** 申报总价 */
    private String declTotal;

    /** 产销国 */
    private String country;

}

