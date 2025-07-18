//package cn.szhg.tduck.framework.webhook.service.sender;
//
//import cn.hutool.core.date.LocalDateTimeUtil;
//import cn.hutool.core.map.MapUtil;
//import cn.hutool.http.HttpRequest;
//import cn.hutool.http.HttpResponse;
//import cn.hutool.http.HttpStatus;
//import cn.hutool.http.HttpUtil;
//
//import cn.szhg.tduck.common.util.JsonUtils;
//import cn.szhg.tduck.framework.webhook.constant.WebhookEventConstants;
//import cn.szhg.tduck.framework.webhook.entity.WebhookConfigEntity;
//import cn.szhg.tduck.framework.webhook.entity.WebhookEventEntity;
//import cn.szhg.tduck.framework.webhook.entity.event.SendWebHookEvent;
//import cn.szhg.tduck.framework.webhook.exception.SendException;
//import cn.szhg.tduck.framework.webhook.service.WebhookEventService;
//import jakarta.annotation.PostConstruct;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//
//import org.springframework.retry.support.RetryTemplate;
//import org.springframework.stereotype.Service;
//
//import java.util.Map;
//
///**
// * Webhook发送器
// *
// * @author : tduck
// * @since :  2023/03/27 16:17
// **/
//@Service
//@Slf4j
//@RequiredArgsConstructor
//public class WebhookSenderService {
//
//    private final WebhookEventService webhookEventService;
//    private RetryTemplate retryTemplate = null;
//
//    @PostConstruct
//    public void init() {
//        retryTemplate = RetryTemplate.builder()
//                // 最多重试3次
//                .maxAttempts(3)
//                // 指数退避策略
//                .exponentialBackoff(100, 3, 10000)
//                .retryOn(SendException.class)
//                .traversingCauses()
//                .build();
//    }
//
//    public void sendWebhook(WebhookConfigEntity webhookConfig, WebhookEventEntity webhookEvent) {
//        // RetryCallback 重试回调方法
//        retryTemplate.execute(
//                retryContext -> {
//                    try {
//                        boolean success = sendHttp(webhookConfig, webhookEvent);
//                        if (success) {
//                            webhookEvent.setStatus(WebhookEventConstants.WEBHOOK_EVENT_STATUS_SUCCESS);
//                        } else {
//                            webhookEvent.setStatus(WebhookEventConstants.WEBHOOK_EVENT_STATUS_FAILED);
//                            throw new SendException("返回状态码不是200");
//                        }
//                    } catch (Exception e) {
//                        webhookEvent.setStatus(WebhookEventConstants.WEBHOOK_EVENT_STATUS_FAILED);
//                        String msg = "http 推送异常" + e.getMessage();
//                        webhookEvent.setLastError(msg);
//                        throw new SendException(msg);
//                    } finally {
//                        webhookEvent.setRetryTimes(webhookEvent.getRetryTimes() + 1);
//                        webhookEvent.setUpdateTime(LocalDateTimeUtil.now());
//                        webhookEventService.updateById(webhookEvent);
//                    }
//                    return false;
//                },
//                // RecoveryCallback 异常回调方法
//                retryContext -> false);
//    }
//
//
//    /**
//     * http 推送
//     *
//     * @return boolean 是否成功
//     */
//    public boolean sendHttp(WebhookConfigEntity webhookConfig, WebhookEventEntity webhookEvent) {
//        HttpRequest request = null;
//        String url = webhookConfig.getUrl();
//        if (webhookConfig.getRequestType().equals(WebhookConfigEntity.RequestTypeEnum.GET.toString())) {
//            request = HttpUtil.createGet(url);
//        } else {
//            request = HttpUtil.createPost(url);
//        }
//        Map<String, Object> eventData = JsonUtils.jsonToMap(webhookEvent.getEventData());
//        if (eventData == null) {
//            eventData = MapUtil.newHashMap();
//        }
//        eventData.put(SendWebHookEvent.Fields.eventType, webhookEvent.getEventType());
//        eventData.put(SendWebHookEvent.Fields.eventTime, LocalDateTimeUtil.toEpochMilli(webhookEvent.getCreateTime()));
//        request.body(JsonUtils.objToJson(eventData));
//        HttpResponse execute = request.execute();
//        log.debug("http 推送结果：{}", execute.body());
//        return execute.getStatus() == HttpStatus.HTTP_OK;
//    }
//
//}
