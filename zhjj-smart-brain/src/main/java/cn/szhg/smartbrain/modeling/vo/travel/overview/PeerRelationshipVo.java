package cn.szhg.smartbrain.modeling.vo.travel.overview;


import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 旅检大厅同行回参
 * */

@Data
public class PeerRelationshipVo implements Serializable {

    /** 同行数据 */
    private List<PeerPersonVo> detailTimes;

    /** 旅客姓名 */
    private String passName;

    /** 通关次数 */
    private Integer frequency;

}

