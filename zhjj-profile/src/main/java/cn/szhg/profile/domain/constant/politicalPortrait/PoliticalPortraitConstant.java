package cn.szhg.profile.domain.constant.politicalPortrait;

/**
 * 政治生态画像常量类
 *
 * @author jinwuang
 */
public final class PoliticalPortraitConstant {

    /**
     * 监察室名称
     */
    public static final String CHAIR_MAN_SHIP = "监察室";

    /**
     * 深圳海关名称
     */
    public static final String SZ_CUSTOM = "深圳海关";

    /**
     * 全部标识
     */
    public static final String ALL = "ALL";

    /**
     * 空字符串
     */
    public static final String NO_STRING = "";

    /**
     * 分隔符
     */
    public static final String SPLIT = "-";

    /**
     * 海关缓存key
     */
    public static final String CUSTOM_CACHE_KEY = "all:custom:list";

    /**
     * 私有构造函数，防止实例化
     */
    private PoliticalPortraitConstant() {
        throw new UnsupportedOperationException("工具类不允许实例化");
    }
}
