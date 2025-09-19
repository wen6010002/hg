package cn.szhg.api.smartbrain.vo;


import lombok.Data;

import java.io.Serializable;

/**
 * 疑似异常线索数量,画像大屏
 * */

@Data
public class AbnormalCluesVo implements Serializable {
    /** 关区代码 */
    private String customsCode;

    /** 关区线索总数 */
    private Integer allCluesCount;

    /** 关区已处理数 */
    private Integer processedCount;

    /** 关区未处理数 */
    private Integer unprocessedCount;


}

