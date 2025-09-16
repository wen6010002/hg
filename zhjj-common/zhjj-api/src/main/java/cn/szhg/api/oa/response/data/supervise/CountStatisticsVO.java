package cn.szhg.api.oa.response.data.supervise;

import lombok.Data;

/**
 * 统计数量结果VO
 */
@Data
public class CountStatisticsVO {
    
    /**
     * 分组值
     */
    private String value;
    
    /**
     * 统计数量
     */
    private Integer count;
}