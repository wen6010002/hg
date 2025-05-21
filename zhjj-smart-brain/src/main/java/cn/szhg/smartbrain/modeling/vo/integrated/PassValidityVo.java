package cn.szhg.smartbrain.modeling.vo.integrated;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;


@Data
public class PassValidityVo extends ModelHomeVo {

    /** 口岸类型 */
    @TableField(value = "customs_type")
    private String customsType;

    /** 时效描述 */
    @TableField(value = "efficiency_type")
    private String efficiencyType;

    /** 问题时间段 */
    private String problemTime;

}

