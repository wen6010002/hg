package cn.szhg.smartbrain.modeling.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * 关员信息
 */
@Data
public class UserInfoEntity implements Serializable {
    /** 关员姓名*/
    private String realName;

    /** 关员关号*/
    private String userName;
}
