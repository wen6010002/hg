package cn.szhg.smartbrain.modeling.dto.check;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

/**
 * 连续跟科模型入参
 */
@Data
public class GoodsFollowDeptRequestDto extends ModelHomeDto {


    /** 问题主体 */
    private String entityName;

    /** 问题主体类型 */
    private String entityType;

    /** 连续跟科次数 */
    private Integer rCount;

}

