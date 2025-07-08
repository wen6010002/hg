package cn.szhg.api.customsbusiness.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("company_rel")
public class CompanyRel {

    @TableField("TRADE_CO")
    private String tradeCo;

    @TableField("ID_NUMBER")
    private String idNumber;

    @TableField("LAW_MAN")
    private String lawMan;

    @TableField("FULL_NAME")
    private String fullName;

    @TableField("ADDR_CO")
    private String addrCo;

    @TableField("COP_RANGE")
    private String copRange;

    @TableField("COP_GB_CODE")
    private String copGbCode;

    @TableField("SOCIAL_CREDIT_CODE")
    private String socialCreditCode;
}
