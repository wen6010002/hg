package cn.szhg.api.admin.response.data;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 部门用户职级数量统计视图对象
 * 用于封装廉政模块中各部门不同职级人员的数量统计信息
 *
 * @author jinwuang
 */
@Data
@AllArgsConstructor
public class UserNumInDeptVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 处级干部数量
     */
    private Integer deptLevel;

    /**
     * 科级干部数量
     */
    private Integer sectionLevel;

    /**
     * 其它级别数量
     */
    private Integer elseLevel;
}
