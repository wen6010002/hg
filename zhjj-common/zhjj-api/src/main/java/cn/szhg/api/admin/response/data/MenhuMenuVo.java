package cn.szhg.api.admin.response.data;


import lombok.Data;

import java.util.List;

@Data
public class MenhuMenuVo {

    private String id;

    private String parentId;

    private String name;

    private String url;

    private Boolean visitFlag;

    private List<MenhuMenuVo> childMenhuMenu;

}
