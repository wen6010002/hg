package cn.szhg.smartbrain.modeling.vo.mail.overview;



import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseLocalVo;

import lombok.Data;

import java.io.Serializable;
import java.util.List;


/**
 * 邮件查验模型散点回参
 * */

@Data
public class MailCheckSplashedVo  implements Serializable {

    /** 散点数据 */
    private List<MailDetailResponseLocalVo> detailTimes;

    /** 开始时间 */
    private String startTime;

    /** 结束时间 */
    private String endTime;

}

