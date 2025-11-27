package cn.szhg.minio.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 通用文件表实体类
 * 对应数据库表：common_file
 * </p>
 *
 * @author jin
 * @since 2025-11-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("common_file")
public class CommonFile implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID) // 雪花ID，若用自增则改为 IdType.AUTO
    private Long id;

    /**
     * 文件类型
     */
    @TableField("type")
    private String type;

    /**
     * 文件原始名称（上传时的文件名，如 report.pdf）
     */
    @TableField("original_file_name")
    private String originalFileName;

    /**
     * 桶名称（实际存储路径，格式如：bucket-name/path/to/file.ext）
     * 注意：虽然字段叫 bucket_name，但注释说明“包含了路径名称”，因此这里存储的是完整 object key
     */
    @TableField("bucket_name")
    private String bucketName;

    /**
     * 文件归属主表ID（如用户ID、订单ID等，用于关联业务）
     */
    @TableField("main_id")
    private Long mainId;

    /**
     * 文件重命名后的显示名称（可选，用于前端展示）
     */
    @TableField("nickname")
    private String nickname;

    /**
     * 创建人ID
     */
    @TableField("create_by")
    private Long createBy;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private LocalDateTime createTime;

    /**
     * 更新人ID
     */
    @TableField("update_by")
    private Long updateBy;

    /**
     * 更新时间
     */
    @TableField("update_time")
    private LocalDateTime updateTime;

    /**
     * 乐观锁版本号
     */
    @Version
    @TableField("version")
    private Integer version;

    /**
     * 逻辑删除标记（'0' 正常，'1' 已删除）
     * 数据库类型为 char，建议用 String 或 Character，但常见做法是用 String
     */
    @TableLogic
    @TableField("del_flag")
    private String delFlag;
}