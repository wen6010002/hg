package cn.szhg.profile.domain.request.executiveTrace;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author jin
 */
@Data
public class ModelRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 模型id
     */
    private String clueId;

    /**
     * 模型编码
     */
    private String modelCode;
}
