package cn.szhg.api.smartbrain.request;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 行权痕迹请求参数实体类
 * 用于封装行权痕迹查询的各种条件参数
 *
 * @author jinwuang
 */
@Data
public class TraceRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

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
    private String beginTime;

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
    private String queryType;
}
