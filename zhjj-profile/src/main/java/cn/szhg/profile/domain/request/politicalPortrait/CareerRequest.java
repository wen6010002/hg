package cn.szhg.profile.domain.request.politicalPortrait;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * 政治画像职业生涯查询请求参数实体类
 * 用于封装职业生涯轨迹查询的各种筛选条件
 *
 * @author jinwuang
 */
@Data
@Accessors(chain = true)
public class CareerRequest implements Serializable {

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
    private String beginTime;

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
     * 分组类型
     */
    private String groupBy;
}
