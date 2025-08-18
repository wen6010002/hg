package cn.szhg.profile.politicalportrait.domain.entity.career;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * Career查询结果映射
 */
@Data
@NoArgsConstructor
public class CareerEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 个人关号
     */
    private String personCode;

    /**
     * 时间
     */
    private String month;

    /**
     * 角色
     */
    private String role;

    /**
     * 岗位
     */
    private String career;

    /**
     * 结果
     */
    private String result;

    /**
     * 岗位数量
     */
    private Integer careerNum;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 关区号
     */
    private String customsCode;
}
