package cn.szhg.api.customsbusiness.vo.check;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 许可证信息统一回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LicenceSupervisionDataVo implements Serializable {

    /** 许可证编号 */
    private String LicenseNo;

    /** 经营单位 */
    private String tradeName;

    /** 货主单位 */
    private String ownerName;

    /** 许可证生效日期 */
    private String licAllowDate;

    /** 许可证签订日期 */
    private String licSignDate;

    /** 贸易国 */
    private String tradeCountryCn;

    /** 贸易方式 */
    private String tradeModeName;


    /** 商品名称 */
    private String goodsName;

    /** 许可证数量 */
    private String licQty;

    /** 许可证美元总值 */
    private String licPrice;

    /** 备案标志 */
    private String checkMark;

    /** 备注 */
    private String notes;

}

