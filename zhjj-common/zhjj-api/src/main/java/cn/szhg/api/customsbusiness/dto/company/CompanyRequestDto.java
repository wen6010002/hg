package cn.szhg.api.customsbusiness.dto.company;


import cn.szhg.base.request.PageRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 企业信息入参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CompanyRequestDto extends PageRequest implements Serializable {
    /**
     * 企业名称
     */
    private String companyName;

    /**
     * 法定代表人
     */
    private String legalPerson;

    /**
     * 身份证号
     */
    private String idNumber;

    /**
     * 经营场所
     */
    private String businessPlace;

    /**
     * 经营范围
     */
    private String businessNature;
}
