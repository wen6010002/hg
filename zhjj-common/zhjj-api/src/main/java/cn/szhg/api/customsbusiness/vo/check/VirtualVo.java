package cn.szhg.api.customsbusiness.vo.check;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 虚拟实体统一回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VirtualVo implements Serializable {

    /** 来源 */
    private List<String> source;

}

