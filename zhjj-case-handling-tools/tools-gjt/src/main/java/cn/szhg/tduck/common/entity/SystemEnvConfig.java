package cn.szhg.tduck.common.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author : wangqing
 * @description : 系统基础环境配置
 * @create :  2022/01/13 13:39
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SystemEnvConfig {

    /**
     *  系统名称
     */
    private String name;

    /**
     * logo地址
     */
    private String logoImg;

    /**
     * 前端项目域名
     */
    private String webBaseUrl;

    /**
     * 允许三方授权直接登录 无需注册
     */
    private Boolean allowThirdPartyLogin;

    /**
     * 支持的第三方登录类型
     */
    private List<String> thirdPartyLoginTypeList;

}
