package cn.szhg.smartbrain.modeling.vo.inspect.detail;


import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;

/**
 * 主动披露稽查分析模型
 */
@Data
public class DisclosureWorkDetailVo implements Serializable {


    /** 所属关区代码 */
    private String customsCode;

    /** 企业名称*/
    private String assignCompany;

    /** 经办人科室 */
    private String assignDept;

    /** 经办人 */
    private String assignPerson;

    /** 涉及问题类型 */
    private String cncrProbType;

    /** 处理意见*/
    private String dspsOpin;

    /** 主动披露记录创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String disTime;

    /** 结束作业时间  */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String endTime;


    /** 稽查企业 */
    private String enterpriseName;

    /** 稽查开始时间 */
    private String beginJobTime;

    /** 稽查结束时间 */
    private String finishJobTime;

    /** 处理结果 */
    private String handleResult;

    /** 稽查科室 */
    private String handleDept;

    /** 稽查经办人*/
    private String handlePerson;

    /** 稽查缘由  */
    private String inspectReason;
}

