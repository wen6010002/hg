package cn.szhg.machine.producer.domain.entity;

import lombok.Data;

/**
 * 关键字实体类
 *
 * @author szdx Hollis
 */
@Data
public class Keyword {
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 关键字类型 (cheat, country, remarks)
     */
    private String type;
    
    /**
     * 关键字内容
     */
    private String keywords;
    
    /**
     * 创建时间
     */
    private java.time.LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private java.time.LocalDateTime updateTime;
}