package cn.szhg.profile.lianzheng.domain.entity;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 各职级数量表
 */
@Data
public class UserNumInDept implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 处级干部数量
     */
    public String deptLevel;

    /**
     * 科级干部数量
     */
    public String sectionLevel;

    /**
     * 其它级别数量
     */
    public String elseLevel;
}
