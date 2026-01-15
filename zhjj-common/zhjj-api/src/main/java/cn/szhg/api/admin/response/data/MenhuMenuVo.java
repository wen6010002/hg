package cn.szhg.api.admin.response.data;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Data
public class MenhuMenuVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String id;

    private String parentId;

    private String name;

    private String url;

    /**
     * 排序
     */
    private Integer sort;

    private Boolean visitFlag;

    private List<MenhuMenuVo> childMenhuMenu;

}
