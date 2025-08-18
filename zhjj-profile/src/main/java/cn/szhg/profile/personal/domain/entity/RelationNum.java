package cn.szhg.profile.personal.domain.entity;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 关系数量
 *
 * @author jinwuang
 */
@Data
public class RelationNum implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 同学数量
     */
    private Integer classMate;

    /**
     * 同事数量
     */
    private Integer colleague;

    /**
     * 亲属数量
     */
    private Integer relatives;

    /**
     * 同乡数量
     */
    private Integer townsMen;

    /**
     * 同榜数量（同期入职海关）
     */
    private Integer sameManner;

}
