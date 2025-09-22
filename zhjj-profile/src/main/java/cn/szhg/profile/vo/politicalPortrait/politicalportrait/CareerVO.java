package cn.szhg.profile.vo.politicalPortrait.politicalportrait;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serial;
import java.io.Serializable;

/**
 * 政治画像职业生涯查询结果映射实体类
 * 用于封装职业生涯轨迹相关数据
 *
 * @author jinwuang
 */
@Data
@NoArgsConstructor
public class CareerVO implements Serializable {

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
