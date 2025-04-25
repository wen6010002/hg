package cn.szhg.api.admin.response.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户信息
 *
 * @author 30597
 * @since 2025-04-14 11:43
 */
@Data
public class UserInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 用户ID
     */
    private String userId;

    /**
     * 用户三统一id
     */
    private String userSantongyiId;

    /**
     * 用户名称
     */
    private String realname;

    /**
     * 用户名I(关号)
     */
    private String username;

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
     * 用户姓名的拼音
     */
    private String pingyinName;

    /**
     * 用户的创建时间
     */
    private LocalDateTime createTime;


    /**
     * 用户权限
     */
    private String permissionList;


    /**
     * 用户角色
     */
    private String roleList;
}
