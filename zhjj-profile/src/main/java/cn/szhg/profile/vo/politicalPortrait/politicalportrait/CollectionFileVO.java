package cn.szhg.profile.vo.politicalPortrait.politicalportrait;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 政治画像收集文件实体类
 * 用于封装政治画像相关的文件信息
 *
 * @author jinwuang
 */
@Data
@NoArgsConstructor
public class CollectionFileVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 文件ID
     */
    private String id;

    /**
     * 关区名称
     */
    private String customCode;

    /**
     * 文件类型
     */
    private String fileType;

    /**
     * 文件年份
     */
    private String fileYear;

    /**
     * 文件名称
     */
    private String fileName;

    /**
     * 文件年份列表（请求用）
     */
    private List<String> fileYears;

    /**
     * 预览链接
     */
    private String previewUrl;

    /**
     * 下载链接
     */
    private String downloadUrl;

    /**
     * 桶名
     */
    private String bucketName;

    /**
     * 修改后文件名（带路径）
     */
    private String nickname;
}
