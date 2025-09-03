package cn.szhg.profile.politicalPortrait.vo.career;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Data
@NoArgsConstructor
public class CareerVO implements Serializable {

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
