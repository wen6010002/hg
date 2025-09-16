package cn.szhg.api.smartbrain.response.data;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 问题模型结果信息
 */
@Data
public class AllClueInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 科室
     */
    private String dept;

    /**
     * 疑似问题业务主体
     */
    private String entityName;

    /**
     * 问题模型（SQL中：concat('模型-', model_info.model_name)）
     */
    private String problemModel;

    /**
     * 问题时间（对应 start_time）
     */
    private LocalDate problemTime;
}