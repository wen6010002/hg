package cn.szhg.smartbrain.modeling.dto.check;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;



@Data
public class ModifyDistributionFocusRequestDto extends ModelHomeDto {

    /** 监督主体*/
    private String personName;

    /** 监管主体*/
    @TableField(value = "entity_name")
    private String entityName;

    /** 监管对象主体 */
    @TableField(value = "entity_type")
    private String entityType;

    /** 集中度 */
    @TableField(value = "concentration")
    private String concentration;

}

