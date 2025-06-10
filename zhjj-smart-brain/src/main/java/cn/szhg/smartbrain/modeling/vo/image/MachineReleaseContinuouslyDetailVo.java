package cn.szhg.smartbrain.modeling.vo.image;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import lombok.Data;


@Data
public class MachineReleaseContinuouslyDetailVo{



    /** 报关单号 */
    private String entryId;

    /** 舱单号 */
    private String manifestId;

    /** 查验任务单号 */
    private String inspectionRecordNo;

    /** 运输方式 */
    private String trafModeCn;

    /** 机检审批科长 */
    private String macChief;

    /** 机件查验处理意见 */
    private String macProcIdea;

    /** 机检查验日期 */
    private String macCheckDate;

}

