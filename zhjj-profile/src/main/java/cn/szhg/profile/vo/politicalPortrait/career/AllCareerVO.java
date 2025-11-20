package cn.szhg.profile.vo.politicalPortrait.career;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 政治画像职业生涯视图对象
 * 用于封装个人在不同部门的岗位信息
 *
 * @author jinwuang
 */
@Data
@NoArgsConstructor
public class AllCareerVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 岗位
     */
    private String career;

    /**
     * 部门名称
     */
    private String deptName;
}
