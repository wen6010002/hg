package cn.szhg.smartbrain.modeling.vo.travel;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 小车道跟科模型出参
 */
@Data
public class TravelDrivewayVo extends ModelHomeVo {

    /** 问题主体类型 */
    private String entityType;

    /** 问题起止时间 */
    private String problemTime;

    /** 问题主体中文 */
    private String entityName;

    /** 监督对象 */
    private String deptName;

    /** 监督对象类型 */
    private String deptType;

    /** 连续跟科次数 */
    @TableField(value = "rcount")
    private String rCount;


}

