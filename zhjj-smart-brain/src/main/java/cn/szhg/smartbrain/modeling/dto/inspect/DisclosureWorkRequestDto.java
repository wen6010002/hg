package cn.szhg.smartbrain.modeling.dto.inspect;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

/**
 * 主动披露入参
 */
@Data
public class DisclosureWorkRequestDto  implements Serializable {

    /** 企业名称*/
    private String companyName;


    /** 经办人姓名 */
    private String personName;

    /** 线索号 */
    private String id;


    /** 所属关区代码 */
    private String customsCode;

    /** 线索状态 */
    @NotNull(message = "线索状态不能为空")
    private Integer active;

}

