package cn.szhg.oa.domain.entity.xczg.request;

import cn.szhg.base.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ExaminePageRequest extends PageRequest {


    /**
     * 项目名称
     */
    String title;

    /**
     * 排序字段
     */
    String orderByColumn;

    /**
     * 是否升序
     */
    Boolean isAsc;

    /**
     * 主表类型
     */
    String type;

}
