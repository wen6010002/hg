package cn.szhg.oa.domain.entity.jdgz.request;

import cn.szhg.base.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 专项监督分页查询请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ZxjdPageRequest extends PageRequest {

    /**
     * 专项监督名称
     */
    private String zxjdName;

    /**
     * 专项监督类型
     * { label: '党委纪检组专项监督', value: '0' },
     * { label: '派驻纪检组专项监督', value: '1' }
     */
    private String zxjdType;

    /**
     * 监督主体名称
     */
    private String subjectPersonName;

    /**
     * 创建人姓名
     */
    private String createName;

    /**
     *  状态
     */
    private String status;

    /**
     * 排序字段
     */
    private String orderByColumn;

    /**
     * 是否升序
     */
    private Boolean isAsc;

}
