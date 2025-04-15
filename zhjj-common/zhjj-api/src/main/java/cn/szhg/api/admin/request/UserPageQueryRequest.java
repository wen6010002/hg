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
     * 密码
     */
    private String password;

    /**
     * 邮件
     */
    private String email;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 用户的顺序值
     */
    private Integer sort;

    /**
     * 用户的行政级别
     */
    private String rankName;

    /**
     * 职务（领导）
     */
    private String positionName;

    /**
     * 用户的全路径
     */
    private String userAllPath;

    /**
     * 用户在三统一的id
     */
    private String userSantongyiId;

    /**
     * 用户姓名的拼音
     */
    private String pingyinName;


}
