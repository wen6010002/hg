//package cn.szhg.tduck.framework.webhook.controller;
//
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.common.validator.ValidatorUtils;
//import cn.szhg.tduck.framework.webhook.entity.WebhookConfigEntity;
//import cn.szhg.tduck.framework.webhook.entity.WebhookEventEntity;
//import cn.szhg.tduck.framework.webhook.service.WebhookConfigService;
//import cn.szhg.tduck.framework.webhook.service.sender.WebhookSenderService;
//import com.baomidou.mybatisplus.core.toolkit.Wrappers;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDateTime;
//
///**
// * Webhook配置
// *
// * @author tduck-gen
// * @since 2023-03-27 13:50:06
// */
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/webhook/config")
//public class WebhookConfigController {
//
//    private final WebhookConfigService webhookConfigService;
//    private final WebhookSenderService webhookSenderService;
//
//    /**
//     * 获取Webhook配置详细信息
//     */
//    @GetMapping(value = "/")
//    public Result<WebhookConfigEntity> getInfo(@RequestParam String sourceType, @RequestParam String sourceId) {
//        return Result.success(webhookConfigService.getOne(Wrappers.<WebhookConfigEntity>lambdaQuery()
//                .eq(WebhookConfigEntity::getSourceType, sourceType)
//                .eq(WebhookConfigEntity::getSourceId, sourceId)));
//    }
//
//    /**
//     * 新增Webhook配置
//     */
//    @PostMapping("save")
//    public Result<Boolean> save(@RequestBody WebhookConfigEntity webhookConfig) {
//        ValidatorUtils.validateEntity(webhookConfig);
//        return Result.success(webhookConfigService.saveWebhookConfig(webhookConfig));
//    }
//
//
//    /**
//     * 发送测试消息
//     */
//    @PostMapping("sendTest")
//    public Result<Boolean> sendTest(@RequestBody WebhookConfigEntity webhookConfig) {
//        ValidatorUtils.validateEntity(webhookConfig);
//        WebhookEventEntity webhookEvent = new WebhookEventEntity();
//        webhookEvent.setEventType("test");
//        webhookEvent.setSourceId("test");
//        webhookEvent.setEventData("test");
//        webhookEvent.setCreateTime(LocalDateTime.now());
//        return Result.success(webhookSenderService.sendHttp(webhookConfig, webhookEvent));
//    }
//
//}
