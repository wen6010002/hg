package cn.szhg.api.customsbusiness.vo.mail;


import lombok.Data;

import java.io.Serializable;

/**
 * 邮件查验审批信息统计
 * */
@Data
public class MailFocusStatisticsVo implements Serializable {

    /** 科室 */
    private String deptName;

    /** 查验人员 */
    private String checkPerson;

    /** 查验次数 */
    private Integer checkCount;

    /** 查获次数 */
    private Integer caughtCount;

    /** 查获率 */
    private Double caughtRate;

}

