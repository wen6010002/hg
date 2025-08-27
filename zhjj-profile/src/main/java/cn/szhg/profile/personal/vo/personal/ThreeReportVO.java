package cn.szhg.profile.personal.vo.personal;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class ThreeReportVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 时间
     */
    private String time;

    /**
     * 文件名
     */
    private String fileName;

    /**
     * 操作
     */
    private String operation;
}
