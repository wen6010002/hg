package cn.szhg.profile.politicalPortrait.vo.supervise;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 办文 各项数据统计结果
 */
@Data
public class BanwenNumVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Integer zywj;

    private Integer cswby;

    private Integer wbyrc;

}
