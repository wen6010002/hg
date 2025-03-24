package cn.szhg.base.entity;

import lombok.Data;

/**
 * 分页条件
 */
@Data
public class PageCondition {

    /**
     * 页码
     */
    private Integer pageNo;

    /**
     * 分页大小
     */
    private Integer pageSize;
}
