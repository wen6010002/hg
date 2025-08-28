package cn.szhg.tduck.framework.accout_auth.entity.enums;

import cn.szhg.tduck.common.entity.IDictEnum;
import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author : wangqing
 * @description : 授权类型
 * @create :  2023/03/07 11:35
 **/
@Getter
@AllArgsConstructor
public enum AuthTypeEnum implements IDictEnum {

    /*
     * 微信开放平台
     */
    WECHAT_OPEN(1, "微信开放平台"),

    /**
     * 微信小程序
     */
    WECHAT_MINI_APP(4, "微信小程序"),

    /**
     * 微信公众号
     */
    WECHAT_MP(5, "微信公众号"),

    /**
     * 企微
     */
    WECHAT_ENTERPRISE(2, "企微"),


    /**
     * 钉钉
     */
    DING_TALK(3, "钉钉");


    @EnumValue
    @JsonValue
    private Integer value;

    private String desc;


}
