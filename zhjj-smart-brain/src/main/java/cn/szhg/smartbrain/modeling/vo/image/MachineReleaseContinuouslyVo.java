package cn.szhg.smartbrain.modeling.vo.image;



import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import lombok.Data;

/**
 * 机检连续直放模型回参
 */
@Data
public class MachineReleaseContinuouslyVo extends ModelHomeVo {



    /** 问题主体 */
    private String entityName;


    /** 主体类型 */
    private String entityType;


    /** 关员名称 */
    private String personName;

    /** 关员类型*/
    private String personType;


    /** 连续直放次数 */
    private String followCount;


    /** 问题开始时间 */
    private String problemTime;


    /** 连续天数*/
    private String diffDays;

}

