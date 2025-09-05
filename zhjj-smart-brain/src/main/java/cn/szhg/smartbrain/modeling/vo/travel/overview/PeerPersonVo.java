package cn.szhg.smartbrain.modeling.vo.travel.overview;


import lombok.Data;

import java.io.Serializable;

/**
 * 旅检大厅模型同行数据
 * */

@Data
public class PeerPersonVo implements Serializable {

    /** 旅客姓名1 */
    private String passName;

    /** 旅客姓名2 */
    private String passNameOther;

    /** 通关次数 */
    private Integer frequency;

}

