package cn.szhg.api.oa.response.data.supervise;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 项目立项查询结果
 */
@Data
public class ProjectEstablishVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * ID
     */
    private String id;

    /**
     * 专项监督名称/监督内容
     */
    private String zxjdName;

    /**
     * 监督主体名称
     */
    private String subjectName;

    /**
     * 开始时间
     */
    private String startDate;

    /**
     * 结束时间
     */
    private String endDate;
}
