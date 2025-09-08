package cn.szhg.admin.domain.constant;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-14 16:35
 */
public class CacheNameConstant {
    /**
     * 用户信息与用户名缓存(秒)
     */
    public static final String USER_INFO_CACHE_ID = ":user:username_by_user_id:";
    public static final int USER_INFO_CACHE_EXPIRE = 30 * 60;

    /**
     * 用户角色信息缓存(秒)
     */
    public static final String USER_ROLE_INFO_CACHE_ID = ":user:role_info:user_id:";
    public static final String ROLE_INFO_CACHE_CODE = ":user:role_info:code:";
    public static final int ROLE_INFO_CACHE_EXPIRE = 60 * 60;

    /**
     * 用户角色消息(秒)
     */
    public static final String USER_ROLE_INFO_CACHE = ":user:role_info_by_user_id:";
    public static final int USER_ROLE_INFO_CACHE_EXPIRE = 60 * 60;
    /**
     * 用户权限消息(秒)
     */
    public static final String ROLE_PERMISSION_INFO_CACHE = ":role:permission_info_by_role_id:";
    public static final int ROLE_PERMISSION_INFO_CACHE_EXPIRE = 60 * 60;
    /**
     * 用户门户菜单目录信息缓存(秒)
     */
    public static final String USER_MENHU_INFO_BY_USER_ID = ":user:menhu_info_by_user_id:";
    public static final int USER_MENHU_INFO_CACHE_EXPIRE = 60 * 60;

    /**
     * 树节点类型dept
     */
    public static final String TREE_NODE_TYPE_DEPT = "dept";

    /**
     * 树节点类型user
     */
    public static final String TREE_NODE_TYPE_USER = "user";

}
