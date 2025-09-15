package cn.szhg.machine.producer.domain.request;

import cn.szhg.base.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 档案流转表分页查询请求
 * @author system
 * @since 2025-08-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PageQueryRequest extends PageRequest {

    /**
     * 标签类型
     */
    private String type;


    /**
     * 关键字
     */
    private String keywords;

    /**
     * 说明信息
     */
    private String describes;


}
