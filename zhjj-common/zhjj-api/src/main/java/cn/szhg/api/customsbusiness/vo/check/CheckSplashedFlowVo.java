package cn.szhg.api.customsbusiness.vo.check;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 流程日志回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckSplashedFlowVo extends CheckDetailWorkFlowVo implements Serializable {
    /**
     * 报关单号
     */
    private String entryId;

    /**
     * 操作结果
     */
    private String procResult;

    /**
     * 操作标记
     */
    private String rechkMark;

    /**
     * 操作备注
     */
    private  String rechkComm;
    /**
     * 修改时间
     */
    private String modifyTime;

    private String modifyier;

    private String inspectionRecordNo;
}
