package cn.szhg.smartbrain.modeling.dto.inspect;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 稽查异常操作模型入参
 */
@Data
public class CheckExceptionOperateRequestDto extends ModelHomeDto {


    /** 稽查企业名称 */
    private String companyName;

    /** 稽查人员 */
    private String personName;


}

