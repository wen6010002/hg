package cn.szhg.profile.politicalPortrait.domain.dto.career;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 行权痕迹-请求参数 vo
 */
@Data
public class CareerRequestDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 岗位
     */
    private String career;

    /**
     * 口岸
     */
    private String custom;

    /**
     * 出入境
     */
    private String ieFlag;

    /**
     * 角色
     */
    private String role;

    /**
     * 科室
     */
    private String deptName;

    /**
     * 开始时间 格式（2020-02)
     */
    private String startTime;

    /**
     * 所在时间
     */
    private String rangeTime;

    /**
     * 结束时间 格式（2020-02)
     */
    private String endTime;

    /**
     * 分页大小
     */
    private Integer size;


    /**
     * 分组类型，值为 "RESULT" 或 "ROLE"
     */
    private String groupBy;
}
