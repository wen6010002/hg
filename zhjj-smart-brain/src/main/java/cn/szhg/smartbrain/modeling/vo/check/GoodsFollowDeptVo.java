package cn.szhg.smartbrain.modeling.vo.check;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;



@Data
public class GoodsFollowDeptVo extends ModelHomeVo {

    /** 问题主体类型 */
    private String entityType;

    /** 问题起止时间 */
    private String problemTime;

    /** 问题主体中文 */
    private String entityName;

    /** 监管主体中文 */
    private String personName;

    /** 归属海关 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 连续跟科次数 */
    @TableField(value = "rcount")
    private String rCount;


}

