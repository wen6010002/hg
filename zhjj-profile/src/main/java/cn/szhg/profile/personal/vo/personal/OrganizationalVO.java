package cn.szhg.profile.personal.vo.personal;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 党组织和派驻纪检组评价意见VO
 */
@Data
@AllArgsConstructor
public class OrganizationalVO implements Serializable {

    @Serial
    private final static long serialVersionUID = 1L;

    private String data;
}
