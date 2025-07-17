package cn.szhg.api.customsbusiness.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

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
@TableName("company_rel")
public class CompanyRel implements Serializable {

    /**
     * 注册号
     */
    @TableField("TRADE_CO")
    private String tradeCo;

    /**
     * 身份证号
     */
    @TableField("ID_NUMBER")
    private String idNumber;

    /**
     * 法人
     */
    @TableField("LAW_MAN")
    private String lawMan;

    /**
     * 公司名称
     */
    @TableField("FULL_NAME")
    private String fullName;

    /**
     * 经营场所
     */
    @TableField("ADDR_CO")
    private String addrCo;

    /**
     * 经营范围
     */
    @TableField("COP_RANGE")
    private String copRange;

    /**
     * 组织机构代码
     */
    @TableField("COP_GB_CODE")
    private String copGbCode;

    /**
     * 统一社会信用代码
     */
    @TableField("SOCIAL_CREDIT_CODE")
    private String socialCreditCode;
}
