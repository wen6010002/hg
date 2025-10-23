package cn.szhg.oa.domain.entity.jdgz.request;

import cn.szhg.base.request.PageRequest;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class ZzjdPageRequest extends PageRequest {

    /**
     * 监督工作类型
     */
    private String type;

    /**
     * 监督工作情况
     */
    private String workSituation;

    /**
     * 标签ID
     */
    private String labelId;

    /**
     * 创建人部门
     */
    private String deptName;

    /**
     *  创建人姓名
     */
    private String createName;

    /**
     * 创建开始日期
     */
    private LocalDateTime startDate;

    /**
     * 创建结束日期
     */
    private LocalDateTime endDate;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 排序字段
     */
    private String orderByColumn;

    /**
     * 是否升序
     */
    private Boolean isAsc;
}
