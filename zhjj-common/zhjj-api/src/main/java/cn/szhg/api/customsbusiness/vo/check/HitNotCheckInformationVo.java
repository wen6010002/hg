package cn.szhg.api.customsbusiness.vo.check;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 中控未查验总览页查验记录详情回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class HitNotCheckInformationVo implements Serializable {

    /** 修改时间 */
    private String updateTime;

    /** 出来结果 */
    private String result;

    /** 部门 */
    private String deptName;

    /** 科长 */
    private String chief;
}

