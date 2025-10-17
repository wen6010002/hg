package cn.szhg.oa.util;

/**
 * 拼接用户名工具类
 */
public class UserInfoUtil {

    public static String formatUserName(String userName, String realName) {
        if (realName == null || realName.isEmpty()) {
            return userName;
        }
        if (userName == null || userName.isEmpty()) {
            return realName;
        }
        return String.format("【%s】 %s",  userName, realName);
    }
}
