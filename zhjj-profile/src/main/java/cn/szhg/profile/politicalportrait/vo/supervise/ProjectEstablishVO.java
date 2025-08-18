package cn.szhg.profile.politicalportrait.vo.supervise;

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

    private String id;

    private String zxjdName;

    private String subjectName;

    private String startDate;

    private String endDate;

    private String zxjdType;

}
