package cn.szhg.smartbrain.modeling.vo.check.overview;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 虚拟实体统一回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VirtualLocalVo implements Serializable {

    /** 法人 */
    private String legalPerson;

    /** 经营场所 */
    private String  businessPlace;

    /** 经营范围 */
    private String businessNature;

    /** 企业名称 */
    private String companyName;

}

