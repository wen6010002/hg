package cn.szhg.api.customsbusiness.dto.check;


import cn.szhg.base.request.PageRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 报关单请求入参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckSplashedRequestDto extends PageRequest implements Serializable {
    /**
     * 报关单号
     */
    private String entryId;

    /**
     *集装箱号
     */
    private String contaId;
    /**
     * 验单号
     */
    private String manfiestId;

    /**
     * 模型代码
     */
    private String modelCode;

    /**
     * 查验任务单号
     */
    private String recordNo;

    /**
     * 运输方式
     */
    private String tradeName;

    /**
     *次数/单数
     */
    private String type;

    /**
     * 车牌号
     */
    private String veLicense;

    /**
     *
     */
    private String mId;

    /**
     *
     */
    private Integer resKey;
}
