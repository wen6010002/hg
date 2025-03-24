package cn.szhg.auth.context;

/**
 * Description
 *
 * @author 30597
 * @since 2025-03-10 15:33
 */
public class UseContext {
    private static final ThreadLocal<String> currentCustomsCode = new ThreadLocal<>();

    private UseContext() {
    }
    public static void setCurrentCustomsCode(String cu) {
        currentCustomsCode.set(cu);
    }
    public static String getCurrentCustomsCode() {
        return currentCustomsCode.get();
    }
    public static void removeCurrentCustomsCode() {
        currentCustomsCode.remove();
    }
}
