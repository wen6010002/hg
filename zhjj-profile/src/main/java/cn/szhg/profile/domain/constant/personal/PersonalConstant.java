package cn.szhg.profile.domain.constant.personal;

import java.util.Arrays;
import java.util.List;

/**
 * 数字画像-常量类
 *
 * @author jinwuang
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
     * 头像存储桶名
     */
    public static final String AVATAR_BUCKET_NAME = "images";

    /**
     * 头像存储路径
     */
    public static final String AVATAR_BASE_PATH = "picture/";

    /**
     * 头像命名后缀
     */
    public static final String AVATAR_SUFFIX = ".jpg";

    /**
     * 组织意见数据条数
     */
    public static final int ORGANIZATIONAL_OPINIONS_COUNT = 4;

    /**
     * 评分数据 - 党风廉政
     */
    public static final int DEFAULT_SCORE_PARTY_CONDUCT = 89;

    /**
     * 评分数据 - 工作能力
     */
    public static final int DEFAULT_SCORE_WORK_ABILITY = 78;

    /**
     * 评分数据 - 履职尽责
     */
    public static final int DEFAULT_SCORE_DUTY_PERFORMANCE = 80;

    /**
     * 评分数据 - 团队合作
     */
    public static final int DEFAULT_SCORE_TEAMWORK = 90;

    /**
     * 评分数据 - 创新能力
     */
    public static final int DEFAULT_SCORE_INNOVATION = 88;

    /**
     * 评分数据 - 群众评议
     */
    public static final int DEFAULT_SCORE_PUBLIC_EVALUATION = 69;

    /**
     * 分隔符
     */
    public static final String SEPARATOR = "/";
    /**
     * 共事单位
     */
    public static final String COOPERATIVE_UNIT = "共事单位";
}
