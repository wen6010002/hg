package cn.szhg.oa.domain.entity.xczg.request;


import cn.szhg.base.request.PageRequest;
import groovy.transform.EqualsAndHashCode;
import lombok.Data;


@Data
@EqualsAndHashCode(callSuper = true)
public class FeedBackMeetingQueryPageRequest extends PageRequest {
    /**
     * 被巡查党组织
     */
    private String organizationName;

    /**
     * 分页排序字段
     */
    private String orderByColumn;

    /**
     * 分页排序顺序
     */
    private boolean isAsc;

}
