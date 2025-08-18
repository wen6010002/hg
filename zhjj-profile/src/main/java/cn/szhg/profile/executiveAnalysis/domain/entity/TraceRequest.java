package cn.szhg.profile.executiveAnalysis.domain.entity;

import lombok.Data;

/**
 * 行权痕迹-请求参数
 */
@Data
public class TraceRequest {

    /**
     * 关号
     */
    private String code;

    /**
     * 岗位
     */
    private String career;

    /**
     * 口岸
     */
    private String custom;

    /**
     * 开始时间 格式（2020-02)
     */
    private String startTime;

    /**
     * 结束时间 格式（2020-02)
     */
    private String endTime;

    /**
     * 页码
     */
    private Integer current;

    /**
     * 分页大小
     */
    private Integer size;

    /**
     * 分组类型，值为 "RESULT" 或 "ROLE"
     */
    private String groupBy;
}
