package cn.szhg.tduck.framework.accout_auth.entity;

import cn.szhg.tduck.common.entity.BaseEntity;
import cn.szhg.tduck.common.handler.JacksonTypeHandler;
import cn.szhg.tduck.framework.accout_auth.entity.enums.AuthTypeEnum;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * 第三方用户授权信息对象 ac_user_authorize
 *
 * @author tduck-gen
 * @date 2023-03-07 11:33:31
 */
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@TableName(value = "ac_user_authorize", autoResultMap = true)
public class UserAuthorizeEntity extends BaseEntity {

    /**
     * 第三方平台类型
     */
    private AuthTypeEnum type;

    /**
     * 平台AppId
     */
    private String appId;

    /**
     * 平台OpenId
     */
    private String openId;


    /**
     * 微信平台唯一ID
     */
    private String unionId;


    /**
     * 平台用户名
     */
    private String username;

    /**
     * 用户Id
     */
    private String userId;


    /**
     * 平台用户信息
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> userInfo;


    public UserAuthorizeEntity(String openId, String username, String unionId) {
        this.openId = openId;
        this.username = username;
        this.unionId = unionId;
    }

    public UserAuthorizeEntity(AuthTypeEnum type, String openId, String unionId, String userId, String username) {
        this.type = type;
        this.openId = openId;
        this.unionId = unionId;
        this.userId = userId;
        this.username = username;
    }
}
