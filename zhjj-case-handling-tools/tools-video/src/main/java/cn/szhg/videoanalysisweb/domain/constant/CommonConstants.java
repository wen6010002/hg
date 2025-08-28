package cn.szhg.videoanalysisweb.domain.constant;

/**
 * &#064;description:  通用的常量
 * &#064;author:  smalljop
 * &#064;create:  2018-09-27 13:25
 **/
public interface CommonConstants {

    /**
     * 判断为否
     */
    Integer FLAG_NO = 0;

    /**
     * 判断为是
     */
    Integer FLAG_YES = 1;

    /**
     * 初始版本号
     */
    Integer VERSION_INIT = 1;

    /**
     * 超级管理员用户id
     */
    String SUPER_ADMIN_ID = "1";
    /**
     * 用户：超级管理员 user_id 1
     */
    String USER_SUPER_ADMIN_ID = "1";
    /**
     * 角色：超级管理员 role_id 1
     */
    String ROLE_SUPER_ADMIN_ID = "1";
    /**
     * 菜单：顶层菜单menu_id 0
     */
    String MENU_ROOT_ID = "0";
    /**
     * 部门：顶层菜单dept_id 0
     */
    String DEPT_ROOT_ID = "0";

    /**
     * 用户正常状态
     * 1:正常 0 :禁用
     */
    Integer USER_NORMAL_STATUS = 1;

    /**
     * 文件下载content_type
     */
    String FILE_DOWNLOAD_CONTENT_TYPE = "application/octet-stream;charset=UTF-8";

    /**
     * 跳转url
     */
    String JUMP_URL_KEY = "jumpUrl";

    /**
     * sql限制语句
     */
    String SQL_LIMIT_ONE = " LIMIT 1 ";

    /**
     * url_separator
     */
    String URL_SEPARATOR = "/";
}
