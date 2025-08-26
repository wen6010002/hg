package cn.szhg.api.neo4j.response.data;


import lombok.Data;
import java.io.Serial;
import java.io.Serializable;

/**
 * @author jinwuang
 */
@Data
public class Relation implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * id
     */
    private String id;

    /**
     * 名字
     */
    private String name;

    /**
     * 关系名
     */
    private String relationName;

    /**
     * 性别
     */
    private String gender;

    /**
     * 头像
     */
    private String avater;

    /**
     * 是否能够进入画像
     */
    private boolean clickEnable;

    private Integer number;

    /**
     * 类型
     */
    private  String type;

}
