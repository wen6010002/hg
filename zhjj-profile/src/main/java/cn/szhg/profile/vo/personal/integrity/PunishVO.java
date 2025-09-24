package cn.szhg.profile.vo.personal.integrity;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * 惩罚情况视图对象
 * 用于封装个人纪律惩罚和组织处理情况
 *
 * @author jinwuang
 */
@Data
@Accessors(chain = true)
public class PunishVO implements Serializable {
    @Serial
    private final static long serialVersionUID = 1L;
    /**
     * 类型
     */
    private String type;

    /**
     * 办理时间
     */
    private String handleTime;

    /**
     * 问题描述
     */
    private String problemDesc;

    /**
     * 处置方式
     */
    private String handleType;

    /**
     * 组织处理
     */
    private String handleDetail;

    /**
     * 结论
     */
    private String result;
}
