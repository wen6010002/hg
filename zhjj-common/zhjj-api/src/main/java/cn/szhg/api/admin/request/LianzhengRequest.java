package cn.szhg.api.admin.request;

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
public class LianzhengRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 关号
     */
    private String code;

    /**
     * 姓名
     */
    private String name;

    /**
     * 分页大小
     */
    private Integer size;

    /**
     * 分页页码
     */
    private Integer current;

    /**
     * 部门Id
     */
    private String deptId;
}
