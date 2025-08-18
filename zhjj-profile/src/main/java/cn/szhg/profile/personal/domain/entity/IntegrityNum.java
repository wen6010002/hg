package cn.szhg.profile.personal.domain.entity;

import cn.szhg.api.admin.response.data.Integrity;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * 纪检监察-统计数量
 *
 * @author jinwuang
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class IntegrityNum extends Integrity {

    /**
     * 信访举报数量
     */
    private Integer petition;

    /**
     * 问责情况数量
     */
    private Integer askDuty;

}
