package cn.szhg.oa.domain.entity.supervise.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 监督工作日志列表DTO
 */
@Data
public class SuperviseLogListDto implements Serializable {

    /**
     * ID
     */
    private String id;

    /**
     * 意见
     */
    private String opinion;

    /**
     * 工作时间
     */
    private String workTime;

    @Serial
    private static final long serialVersionUID = 1L;
}