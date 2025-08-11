package cn.szhg.smartbrain.modeling.vo.image;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import lombok.Data;

/**
 * 审像退改回参
 */
@Data
public class MachineRevertVo extends ModelHomeVo {

    /** 审核人员 */
    private String personName;

    /** 问题日期*/
    private String problemTime;

    /** 问题主体 */
    private String entityName;

    /** 主体类型 */
    private String entityType;


}

