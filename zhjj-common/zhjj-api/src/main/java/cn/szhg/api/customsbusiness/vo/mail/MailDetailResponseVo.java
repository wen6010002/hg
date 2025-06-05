package cn.szhg.api.customsbusiness.vo.mail;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 邮件查验回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MailDetailResponseVo implements Serializable {

    /** 邮件单号 */
    private String mailNo;

    /** 申报口岸 */
    private String declPort;

    /** 进出境标志 */
    private String flag;

    /** 邮件主体 */
    private String mailObject;

    /** 发件人 */
    private String sendName;

    /** 发件人电话 */
    private String sendTel;

    /** 收件人 */
    private String recvName;

    /** 收件人电话 */
    private String recvTel;

    /** 主要商品 */
    private String mainGoodsName;

    /** 国家 */
    private String country;

    /** 科室 */
    private String deptName;

    /** 查验人员1 */
    private String checkPersonFirst;

    /** 查验人员2 */
    private String checkPersonSecond;

    /** 查验时间 */
    private String checkDate;

    /** 查验结果 */
    private String checkResult;

}

