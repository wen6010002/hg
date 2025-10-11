package cn.szhg.api.smartbrain.vo.executiveTrace;

import cn.szhg.api.customsbusiness.vo.mail.MailFocusStatisticsVo;
import cn.szhg.api.smartbrain.vo.overview.MailCheckSplashedVo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 关联大脑总览-邮件数据
 */
@Data
public class MailDataVO implements Serializable {

    /** 邮件查验审批分布数据 */
    private List<MailFocusStatisticsVo> mailFocusStatisticsVos;

    /** 邮件散点数据 */
    private MailCheckSplashedVo mailCheckSplashedVo;


}
