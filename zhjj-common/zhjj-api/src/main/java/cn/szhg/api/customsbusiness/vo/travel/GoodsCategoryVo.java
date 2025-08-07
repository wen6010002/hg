package cn.szhg.api.customsbusiness.vo.travel;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * todo
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GoodsCategoryVo implements Serializable {

    /** 线索号 */
    private String categoryCode;

    /** 创建时间 */
    private String categoryName;

}


