package cn.szhg.api.customsbusiness.vo.check;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 报关单流程日志统一回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckDetailEntryWorkFlowVo implements Serializable {

    /** 流程状态 */
    private String stepName;

    /** 执行时间 */
    private String createTime;

}

