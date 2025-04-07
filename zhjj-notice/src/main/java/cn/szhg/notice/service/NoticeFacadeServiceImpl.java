package cn.szhg.notice.service;

import cn.szhg.api.notice.service.NoticeFacadeService;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.notice.entity.enums.FileEmergency;
import cn.szhg.notice.entity.enums.TaskLevel;
import cn.szhg.notice.entity.enums.TaskStatus;
import cn.szhg.notice.service.H4AService.MsgService;
import cn.szhg.notice.service.H4AService.MsgServiceSoap;
import cn.szhg.notice.service.H4AService.NotifyService;
import cn.szhg.notice.service.H4AService.NotifyServiceSoap;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.net.URLEncoder;
import java.util.Date;
import java.util.GregorianCalendar;

/**
 * 通用HB012发邮件服务
 */
@Service
@Slf4j
@RequiredArgsConstructor
@DubboService(version = "1.0.0")
public class  NoticeFacadeServiceImpl implements NoticeFacadeService {

    private final NotifyService notifyService ;

    private final MsgService msgService ;
    /**
     * 获取对应的appId
     */
    @Value("${h4a.config.appID}")
    private String appId;
    @Value("${h4a.config.hb2012NotifyUrl}")
    private String hb2012NotifyUrl;
    /**
     * 通知开关是否开启
     */
//    @Value("${notify.config.notify_switch}")
//    private Boolean notifySwitch;
//
//    @Value("${notify.config.notify_test_switch}")
//    private Boolean notifyTestSwitch;
//
//    @Value("${notify.config.default_from_user_id}")
//    private String defaultFromUserId;
//
//    @Value("${notify.config.default_from_user_name}")
//    private String defaultFromUserName;
//
//    @Value("${notify.config.default_to_user_id}")
//    private String defaultToUserId;
//
//    @Value("${notify.config.default_to_user_name}")
//    private String defaultToUserName;

    /**
     * 向HB2012发送待办提醒
     *
     * @param detailContent 放置到HB2012用户打开通知后的页面显示内容
     * @param hrefContent   提醒对方后，在HB2012上展示的链接内容
     * @param fromUserId    发送人的id，对应sys_user表中的 santongyi_user_id
     * @param fromUserName  发送人的姓名
     * @param toUserId      接收人的id 对应sys_user 表中的santongyi_user_id
     * @param toUserName    接收人的姓名
     */
    public ResponseEntity<?> sendMsgToHB2012(String detailContent, String hrefContent, String fromUserId, String fromUserName, String toUserId, String toUserName) {
//
//        // 设置默认值，默认由官方发送短信
//        if (fromUserId == null) {
//            fromUserId = defaultFromUserId;
//        }
//        if (fromUserName == null) {
//            fromUserName = defaultFromUserName;
//        }
//
//        // 如果通知开关关闭，不发送通知
//        if (!notifySwitch) {
//            log.info("hb2012:页面详情内容：" + detailContent + ",链接展示内容：" + hrefContent + ",发送人姓名：" + fromUserName + "【" + fromUserId + "】,接收人姓名：" + toUserName + "【" + toUserId + "】");
//            return ResponseEntity.ok(NotificationStatus.SWITCH_OFF.getDescription());
//        }
//
//        GregorianCalendar calT = new GregorianCalendar();
//        calT.setTime(new Date());
//        XMLGregorianCalendar gc = null;
//        // 封装发送信息
//        try {
//            // todo 使用了反射 可能会报错
//            gc = DatatypeFactory.newInstance().newXMLGregorianCalendar(calT);
//            NotifyService notifyService = new NotifyService(NotifyService.WSDL_LOCATION);
//            NotifyServiceSoap notifyServiceSoap = notifyService.getNotifyServiceSoap();
//
//            if (!notifyTestSwitch) {
//                notifyServiceSoap.sendTasks(appId, appId, TaskLevel.NORMAL, FileEmergency.NONE, TaskStatus.TONG_ZHI, gc, hrefContent, IdWorker.get32UUID(),
//                        hb2012NotifyUrl + "/toNotifyPage?detailContent=" + URLEncoder.encode(detailContent, "UTF-8") + "&",
//                        fromUserId, fromUserName, toUserId, toUserName);
//                log.info("hb2012:页面详情内容：" + detailContent + ",链接展示内容：" + hrefContent + ",发送人姓名：" + fromUserName + "【" + fromUserId + "】,接收人姓名：" + toUserName + "【" + toUserId + "】");
//                return ResponseEntity.ok(NotificationStatus.SWITCH_ON.getDescription());
//            } else {
//                //"b201f9c9-1030-442e-b9e3-a8659cd416fa" , "李键"
//                notifyServiceSoap.sendTasks(appId, appId, TaskLevel.NORMAL, FileEmergency.NONE, TaskStatus.TONG_ZHI, gc, hrefContent, IdWorker.get32UUID(),
//                        hb2012NotifyUrl + "/toNotifyPage?detailContent=" + URLEncoder.encode(detailContent, "UTF-8") + "&",
//                        fromUserId, fromUserName, defaultToUserId, defaultToUserName);
//                log.info("hb2012:页面详情内容：" + detailContent + ",链接展示内容：" + hrefContent + ",发送人姓名：" + fromUserName + "【" + fromUserId + "】,接收人姓名：" + toUserName + "【" + toUserId + "】");
//                return ResponseEntity.ok(NotificationStatus.SWITCH_TEST.getDescription());
//            }
//        } catch (DatatypeConfigurationException | UnsupportedEncodingException e) {
//            log.error("发送通知到HB2012失败：fromUserName:" + fromUserName + " toUserName:" + toUserName + " 内容：" + hrefContent);
//            e.printStackTrace();
//            return ResponseEntity.error(HttpStatus.INTERNAL_SERVER_ERROR,NotificationStatus.SEND_TO_HB2012_FAILED.getDescription());
//        }
        return null;
    }

    @Override
    public Boolean sendH2012Notice(String toUserSanTongYiId,String toCustomsCode,String message) {
        try{
            GregorianCalendar calT = new GregorianCalendar();
            calT.setTime(new Date());
            XMLGregorianCalendar gc = DatatypeFactory.newInstance().newXMLGregorianCalendar(calT);
            NotifyServiceSoap notifyServiceSoap = notifyService.getNotifyServiceSoap();
            notifyServiceSoap.sendTasks(appId, appId, TaskLevel.NORMAL, FileEmergency.NONE, TaskStatus.TONG_ZHI, gc, message, IdWorker.get32UUID(),
                    hb2012NotifyUrl + "/toNotifyPage?detailContent=" + URLEncoder.encode(message, "UTF-8") + "&",
                    "", "", toUserSanTongYiId, toCustomsCode);
            return Boolean.TRUE;
        }catch (Exception e){
            log.error("发送短信失败：{}", e.getMessage());
            return Boolean.FALSE;
        }
    }

    @Override
    public Boolean sendMsg(String toUserSanTongYiId,String toCustomsCode,String message) {
        log.info("发送给用户【{}】id为【{}】发送内容为: {}", toCustomsCode,toUserSanTongYiId,message);
        try{
            MsgServiceSoap msgServiceSoap = msgService.getNotifyServiceSoap();
            msgServiceSoap.sendSMS(toCustomsCode, toUserSanTongYiId, message);
            return Boolean.TRUE;
        }catch (Exception e){
            log.error("发送短信失败：{}", e.getMessage());
            return Boolean.FALSE;
        }
    }
}
