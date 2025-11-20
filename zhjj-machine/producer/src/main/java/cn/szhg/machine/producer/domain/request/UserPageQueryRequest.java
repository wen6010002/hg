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
public class UserPageQueryRequest extends PageRequest {

    /**
     * 名字
     */
    private String realName;


    /**
     * 关号
     */
    private String username;

    /**
     * 角色类型
     */
    private char role;


}
