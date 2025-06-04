package cn.szhg.api.customsbusiness.vo;


import lombok.Data;

import java.io.Serializable;


@Data
public class GoodsCategoryVo implements Serializable {

    /** 线索号 */
    private String categoryCode;

    /** 创建时间 */
    private String categoryName;

}


