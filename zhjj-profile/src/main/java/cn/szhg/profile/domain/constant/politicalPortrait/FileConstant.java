package cn.szhg.profile.domain.constant.politicalPortrait;

/**
 * 政治生态画像 文件相关常量类
 * @author jin
 */
public final class FileConstant {

    /**
     * 政治生态画像文件存储的MinIO桶名称
     * 用于指定文件存储的根目录
     */
    public static final String PROFILE_MINIO_BUCKET = "profile";

    /**
     * 政治生态画像文件访问的URI路径
     * 用于构建文件访问的URL路径
     */
    public static final String PROFILE_MINIO_FILE_URI = "file";

}
