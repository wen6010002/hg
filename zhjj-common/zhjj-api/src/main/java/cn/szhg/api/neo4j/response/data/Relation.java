package cn.szhg.api.neo4j.response.data;


import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author jinwuang
 */
@Data
@Accessors(chain = true)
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
    private String avatar;

    /**
     * 是否能够进入画像
     */
    private boolean clickEnable = false;

    private Integer number;

    /**
     * 类型
     */
    private  String type;

    /**
     * 科室
     */
    private String dept;

    /**
     * 学历
     */
    private String profession;

    /**
     * 学历
     */
    private String fullAcademic;
}
