package cn.szhg.profile.personal.constant;

import java.util.Arrays;
import java.util.List;

/**
 * 数字画像-常量类
 */
public final class PersonalConstant {

    /**
     * 已办理 函文件公开
     */
    public static final String STATUS_FINISH = "5";

    /**
     * LocalDate日期格式
     */
    public static final String LOCAL_DATE_FORMAT = "yyyy-MM-dd";

    /**
     * 党纪处分列举类型
     */
    public static final List<String> LIST_PARTY_LIST = Arrays.asList("警告", "记过", "记大过", "降级", "撤职", "开除");

    /**
     * 政务处分列举类型
     */
    public static final List<String> TATLE_INFO_LIST = Arrays.asList("党内警告", "严重警告", "撤销党内职务", "留党察看", "开除党籍");

    /**
     * 头像存储路径
     */
    public static final String AVATAR_BASE_PATH = "/file/image/";

    /**
     * 头像命名后缀
     */
    public static final String AVATAR_SUFFIX = ".jpg";

}
