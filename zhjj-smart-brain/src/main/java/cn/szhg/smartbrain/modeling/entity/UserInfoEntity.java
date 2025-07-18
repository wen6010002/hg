package cn.szhg.smartbrain.modeling.entity;

import lombok.Data;

@Data
public class UserInfoEntity {
    /** 关员姓名*/
    private String realName;

    /** 关员关号*/
    private String userName;
}
