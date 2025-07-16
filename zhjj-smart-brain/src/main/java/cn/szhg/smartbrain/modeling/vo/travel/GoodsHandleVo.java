package cn.szhg.smartbrain.modeling.vo.travel;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 物品处置模型回参
 */
@Data
public class GoodsHandleVo extends ModelHomeVo {

    /** 科室*/
    @TableField(value = "dept_name")
    private String deptName;

    /** 问题主体 */
    @TableField(value = "problem_entity")
    private String problemEntity;


    /** 旅检查验人员信息*/
    @TableField(value = "check_chief_code")
    private String checkChiefCode;

    /** went时间 */
    private String problemTime;

}

