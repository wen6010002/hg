package cn.szhg.api.admin.request;

import cn.szhg.base.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-14 14:16
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserPageQueryRequest extends PageRequest {
    private String userId;
    /**
     * 真实名称
     */
    private String realname;

    /**
     * 用户名I(关号)
     */
    private String username;


    /**
     * 联系电话
     */
    private String phone;


    /**
     * 用户的行政级别
     */
    private String rankName;

    /**
     * 职务（领导）
     */
    private String positionName;

 

}
