package cn.szhg.oa.domain.entity.jdgz.request;

import cn.szhg.base.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class JdgzydPageRequest extends PageRequest {

    /**
     * 一级标签
     */
    private String firstName;

    /**
     * 二级标签
     */
    private String secondName;

    /**
     * 排序字段
     */
    private String orderByColumn;

    /**
     * 是否升序
     */
    private Boolean isAsc;

    /**
     * 模型类型
     */
    private String modelType;

}
