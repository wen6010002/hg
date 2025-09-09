package cn.szhg.api.customsbusiness.vo.mail;


import cn.hutool.core.date.DatePattern;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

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

    /** 进出境时间 */
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime iEDate;

    /** 申报时间 */
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime createDate;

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
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime checkDate;

    /** 查验结果 */
    private String checkResult;


    /** 风险提示 */
    private String riskInfo;

    /** 风险对象 */
    private String riskObject;

    /** 风险类型 */
    private String riskType;

}

