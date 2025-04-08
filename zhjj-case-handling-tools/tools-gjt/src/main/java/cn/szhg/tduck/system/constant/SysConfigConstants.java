package cn.szhg.tduck.system.constant;

/**
 * 系统配置常量
 *
 * @author : smalljop
 */
public interface SysConfigConstants {

    /**
     * 是否开启注册
     */
    String REGISTER_ENABLE = "sys.account.register";

    /***
     * 默认注册角色
     */
    String REGISTER_ROLE = "sys.account.register.roleId";
    /**
     * 默认注册部门
     */
    String REGISTER_DEPT = "sys.account.register.deptId";

    /**
     * 默认密码
     */
    String DEFAULT_PASSWORD = "sys.user.initPassword";

}
