package cn.szhg.smartbrain.modeling.dto.cross;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 电商查验集中度模型入参
 */
@Data
public class CrossBorderFocusRequestDto extends ModelHomeDto {

    /** 集中度 */
    private Float concentration;

    /** 问题主体中文 */
    private String entityName;

    /** 监管主体中文 */
    private String personName;

}

