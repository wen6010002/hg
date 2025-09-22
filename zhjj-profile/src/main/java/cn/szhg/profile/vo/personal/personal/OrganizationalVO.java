package cn.szhg.profile.vo.personal.personal;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 党组织和派驻纪检组评价意见VO
 * 用于封装党组织和派驻纪检组的评价意见数据
 *
 * @author jinwuang
 */
@Data
@AllArgsConstructor
public class OrganizationalVO implements Serializable {

    @Serial
    private final static long serialVersionUID = 1L;

    private String data;
}
