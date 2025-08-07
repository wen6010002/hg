package cn.szhg.smartbrain.modeling.vo.image;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import lombok.Data;

/**
 * 审像查验集中度列表页回参
 */
@Data
public class ImageFocusVo extends ModelHomeVo {


    /** 运输方式*/
    private String trafModeCn;

    /** 科室查验次数 */
    private Integer rcountCheck;

    /** 个人查验次数 */
    private Integer rscountCheck;

    /** 问题主体 */
    private String entityName;

    /** 问题主体类型 */
    private String entityType;


    /** 监管对象主体类型 */
    private String personType;

    /** 监管主体中文拼接 */
    private String personName;

    /** 问题时间 */
    private String problemTime;

    /** 集中度 */
    private String concentration;

}

