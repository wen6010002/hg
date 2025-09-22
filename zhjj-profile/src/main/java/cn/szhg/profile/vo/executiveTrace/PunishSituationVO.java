package cn.szhg.profile.vo.executiveTrace;

import cn.szhg.api.admin.response.data.Integrity;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * 处罚情况VO
 * 用于封装行权痕迹模块的惩戒情况信息
 *
 * @author jinwuang
 */
@EqualsAndHashCode(callSuper = true)
@Data
@JsonIncludeProperties({"orgHandle", "fourForm", "party", "politics"})
public class PunishSituationVO extends Integrity {
    /**
     * 组织处理
     */
    private Integer orgHandle;

    /**
     * 四种形态
     */
    private Integer fourForm;
}
