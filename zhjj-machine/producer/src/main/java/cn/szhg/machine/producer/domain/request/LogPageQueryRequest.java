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
public class LogPageQueryRequest extends PageRequest {

    /**
     * 用户名
     */
    private String username;


    /**
     * 真实姓名
     */
    private String realName;
}
