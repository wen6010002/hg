package cn.szhg.api.customsbusiness.domain.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 企业信息出参
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class CompanyRel implements Serializable {

    /**
     * 注册号
     */
    private String tradeCo;

    /**
     * 身份证号
     */
    private String idNumber;

    /**
     * 法人
     */
    private String lawMan;

    /**
     * 公司名称
     */
    private String fullName;

    /**
     * 经营场所
     */
    private String addrCo;

    /**
     * 经营范围
     */
    private String copRange;

    /**
     * 组织机构代码
     */
    private String copGbCode;

    /**
     * 统一社会信用代码
     */
    private String socialCreditCode;
}
