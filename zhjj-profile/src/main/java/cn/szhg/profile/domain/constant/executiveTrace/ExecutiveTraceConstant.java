package cn.szhg.profile.domain.constant.executiveTrace;

/**
 * 行权痕迹-常量类
 *
 * @author jinwuang
 */
public final class ExecutiveTraceConstant {

    /**
     * 行权痕迹角色之一
     */
    public static final String ROLE_ONE = "查验";

    /**
     * 角色一的计数除数（用于特殊计算逻辑）
     */
    public static final int ROLE_ONE_DIVISOR = 2;

    /**
     * 私有构造函数，防止实例化
     */
    private ExecutiveTraceConstant() {
        throw new UnsupportedOperationException("工具类不允许实例化");
    }
}
