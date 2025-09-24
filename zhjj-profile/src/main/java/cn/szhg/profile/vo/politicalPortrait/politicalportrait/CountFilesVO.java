package cn.szhg.profile.vo.politicalPortrait.politicalportrait;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 文件统计视图对象
 * 用于封装政治画像模块中各类文件的数量统计信息
 *
 * @author jinwuang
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
