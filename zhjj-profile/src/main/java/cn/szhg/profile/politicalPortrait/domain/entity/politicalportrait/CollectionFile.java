package cn.szhg.profile.politicalPortrait.domain.entity.politicalportrait;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * CollectionFileEntity
 */
@Data
@NoArgsConstructor
public class CollectionFile implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 文件ID
     */
    private String id;

    /**
     * 关区名称
     */
    private String customName;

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
     * 文件编号
     */
    private Integer fileNum;
}
