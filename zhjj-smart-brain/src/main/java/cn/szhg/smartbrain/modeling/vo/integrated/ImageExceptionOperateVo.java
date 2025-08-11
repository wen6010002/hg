package cn.szhg.smartbrain.modeling.vo.integrated;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import lombok.Data;

/**
 * 审单异常操作模型回参
 */
@Data
public class ImageExceptionOperateVo extends ModelHomeVo {

    /** 报关单号 */
    private String entryId;

    /** 主体名称 */
    private String entityName;

    /** 主体类型 */
    private String entityType;

    /** 关员 */
    private String personName;

    /** 开始时间 */
    private String problemTime;

    /** 工作时间*/
    private String createDate;
}

