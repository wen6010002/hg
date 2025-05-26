package cn.szhg.smartbrain.home.untils;

import java.util.UUID;

public class UUIDUtils {
    /**
     * 生成一个随机的UUID字符串
     *
     * @return UUID字符串
     */
    public static String getUUID() {
        return UUID.randomUUID().toString();
    }

    public static String getUUIDWithoutDashes() {
        return UUID.randomUUID().toString().replaceAll("-", "");
    }

}
