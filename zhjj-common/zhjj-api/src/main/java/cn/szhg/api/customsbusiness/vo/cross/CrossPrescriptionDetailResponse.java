package cn.szhg.api.customsbusiness.vo.cross;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 跨境电商查验时效详情回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CrossPrescriptionDetailResponse implements Serializable {

    private List<CrossPrescriptionDetailResponseVo> details;
    private Integer total;

}

