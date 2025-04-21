package cn.szhg.admin.domain.constant;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-14 16:35
 */
public class CacheNameConstant {
    /**
     * 用户信息缓存(秒)
     */
    public static final String USER_INFO_CACHE_ID = "user_info:id:";
    public static final String USER_INFO_CACHE_USERNAME = "user_info:username:";
    public static final int USER_INFO_CACHE_EXPIRE = 60 * 24;

    /**
     * 角色信息缓存(秒)
     */
    public static final String ROLE_INFO_CACHE_ID = "role_info:id:";
    public static final String ROLE_INFO_CACHE_CODE = "role_info:code:";
    public static final int ROLE_INFO_CACHE_EXPIRE = 60 * 24;
}
