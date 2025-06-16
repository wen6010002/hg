package cn.szhg.smartbrain.modeling.vo.check.overview;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 虚拟实体统一回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VirtualLocalVo{

    /** 法人 */
    private String legalPerson;

    /** 经营场所 */
    private String  businessPlace;

    /** 经营范围 */
    private String businessNature;

    /** 企业名称 */
    private String companyName;

}

