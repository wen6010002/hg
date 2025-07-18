//package cn.szhg.tduck.framework.webhook.entity;
//
//import cn.szhg.tduck.common.entity.BaseEntity;
//import com.baomidou.mybatisplus.annotation.TableName;
//
//import jakarta.validation.constraints.NotBlank;
//import lombok.Data;
//import lombok.EqualsAndHashCode;
//
///**
// * Webhook配置对象 webhook_config
// *
// * @author tduck-gen
// * @date 2023-03-27 13:50:06
// */
//@Data
//@TableName("webhook_config")
//@EqualsAndHashCode(callSuper = true)
//public class WebhookConfigEntity extends BaseEntity<WebhookConfigEntity> {
//
//    /**
//     * Webhook配置名称
//     */
//    private String hookName;
//
//    /**
//     * 配置的来源类型
//     */
//    @NotBlank(message = "配置的来源类型不能为空")
//    private String sourceType;
//
//    /**
//     * 来源Id
//     */
//    @NotBlank(message = "配置的来源Id不能为空")
//    private String sourceId;
//
//    /**
//     * Webhook的URL地址
//     */
//    @NotBlank(message = "配置的Webhook的URL地址不能为空")
//    private String url;
//
//    /**
//     * Webhook请求类型，如POST、GET等
//     */
//    private String requestType;
//
//
//    /**
//     * 是否启用
//     */
//    private Boolean enabled;
//
//
//    /**
//     * 其他Webhook配置，例如请求头等。以JSON格式存储
//     */
//    private String otherOptions;
//
//
//    /**
//     * requestType 枚举
//     */
//    public enum RequestTypeEnum {
//        /**
//         * POST
//         */
//        POST,
//        /**
//         * Get
//         */
//        GET
//
//    }
//
//
//}
