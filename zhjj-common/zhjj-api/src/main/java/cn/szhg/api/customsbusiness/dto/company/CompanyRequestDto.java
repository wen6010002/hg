package cn.szhg.api.customsbusiness.dto.company;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CompanyRequestDto {
    /**
     * 企业名称
     */
    private String QYMC;

    /**
     * 法定代表人
     */
    private String FDDBR;

    /**
     * 身份证号
     */
    private String SWZH;

    /**
     * 经营场所
     */
    private String ADDR;

    /**
     * 经营范围
     */
    private String JYFW;
}
