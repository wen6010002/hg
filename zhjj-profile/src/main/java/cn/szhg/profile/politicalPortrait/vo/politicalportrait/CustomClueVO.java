package cn.szhg.profile.politicalPortrait.vo.politicalportrait;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class CustomClueVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 线索id
     */
    private String id;

    /**
     * 数据状态
     */
    private String status;

    /**
     * 关区科室
     */
    private String customAndDept;

    /**
     * 关区代码
     */
    private String customCode;

    /**
     * 疑似问题业务主体
     */
    private String object;

    /**
     * 疑似问题类别
     */
    private String scenes;

    /**
     * 模型
     */
    private String model;

    /**
     * 问题时间
     */
    private String clueDate;

    /**
     * 问题地址
     */
    private String url;

    /**
     * 版本
     */
    private Integer version;

}
