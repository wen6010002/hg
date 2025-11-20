package cn.szhg.smartbrain.performance.vo;


import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 线索办结日志
 */
@Data
public class PersonalCluesVo implements Serializable {

    /**
     * 线索号
     */
    private String id;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;


    /**
     * 当前时间
     */
    private LocalDateTime currentTime;

    /**
     * 模型代码
     */
    private String modelCode;

    /**
     * 关区代码
     */
    private String customsCode;

    /** 线索状态 */
    private Integer active;

    /** 间隔天数 */
    private Integer intervalDays;
}

