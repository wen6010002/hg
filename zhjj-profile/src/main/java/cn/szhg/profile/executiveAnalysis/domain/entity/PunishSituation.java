package cn.szhg.profile.executiveAnalysis.domain.entity;

import cn.szhg.api.admin.response.data.Integrity;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * 处罚情况实体类
 */
@EqualsAndHashCode(callSuper = true)
@Data
@JsonIncludeProperties({"orgHandle", "fourForm", "party", "politics"})
public class PunishSituation extends Integrity {
    /**
     * 组织处理
     */
    private Integer orgHandle;

    /**
     * 四种形态
     */
    private Integer fourForm;
}
