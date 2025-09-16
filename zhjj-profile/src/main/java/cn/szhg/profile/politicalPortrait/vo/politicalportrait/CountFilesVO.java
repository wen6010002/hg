package cn.szhg.profile.politicalPortrait.vo.politicalportrait;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * CollectionFileEntity
 */
@Data
@NoArgsConstructor
public class CountFilesVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 文件类型
     */
    private String fileType;

    /**
     * 文件数量
     */
    private Integer fileNum;
}
