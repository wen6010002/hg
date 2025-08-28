package cn.szhg.smartbrain.modeling.vo.inspect;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;

/**
 * 主动披露回参
 */
@Data
public class DisclosureWorkVo  implements Serializable {

     /** 线索号 */
    @TableField(value = "id")
    private String id;

    /** 线索创建时间 */
    @TableField(value = "create_time")
    private String createTime;

    /** 企业名称*/
    @TableField(value = "company_name")
    private String companyName;


    /** 经办人 */
    @TableField(value = "person")
    private String person;


    /** 经办人科室 */
    @TableField(value = "dept_name")
    private String deptName;


    /** 稽查作业单号  */
    @TableField(value = "jc_job_no")
    private String jcJobNo;


    /** 所属关区代码 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 处理人*/
    @TableField(value = "operator")
    private String operator;

    /** 线索状态 */
    @TableField(value = "active")
    private Integer active;
}

