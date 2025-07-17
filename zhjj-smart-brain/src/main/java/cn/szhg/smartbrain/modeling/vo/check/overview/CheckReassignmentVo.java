package cn.szhg.smartbrain.modeling.vo.check.overview;



import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 查验集中度总览页-查验改派返回
 * */

@Data
public class CheckReassignmentVo implements Serializable {

    /** 次数散点数据 */
    private List<CheckReassignmentListVo> detailTimes;

    /** 报关单散点数据 */
    private List<CheckReassignmentListVo> detailEntry;

}

