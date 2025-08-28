package cn.szhg.api.customsbusiness.vo.travel;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 旅检大厅模型详细返回参数
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TravelHallDetailVo implements Serializable {

    /** 唯一备案号 */
    private String uniquePassId;

    /** 备案号 */
    private String passId;

    /** 系统来源 */
    private String idFrom;

    /** 旅客姓名 */
    private String passName;

    /** 出生日期 */
    private String birthDate;

    /** 证件类型 */
    private String certType;

    /** 证件号 */
    private String certNo;

}


