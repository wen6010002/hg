package cn.szhg.notice.service;

import cn.szhg.notice.entity.enums.FileEmergency;
import cn.szhg.notice.entity.enums.TaskLevel;
import cn.szhg.notice.entity.enums.TaskStatus;
import cn.szhg.notice.result.Result;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Date;
import java.util.GregorianCalendar;

/**
 * 通用HB012发邮件服务
 */
@Service
public class  CommonService {
    protected final Logger logger = LoggerFactory.getLogger(getClass());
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
    @Value("${notify.config.notify_switch}")
    private Boolean notifySwitch;

    @Value("${notify.config.notify_test_switch}")
    private Boolean notifyTestSwitch;

    @Value("${notify.config.default_from_user_id}")
    private String defaultFromUserId;

    @Value("${notify.config.default_from_user_name}")
    private String defaultFromUserName;

    @Value("${notify.config.default_to_user_id}")
    private String defaultToUserId;

    @Value("${notify.config.default_to_user_name}")
    private String defaultToUserName;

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
    public Result<?> sendMsgToHB2012(String detailContent, String hrefContent, String fromUserId, String fromUserName, String toUserId, String toUserName) {
        // 如果通知开关关闭，不发送通知
        if (!notifySwitch) {
            logger.info("hb2012:页面详情内容：" + detailContent + ",链接展示内容：" + hrefContent + ",发送人姓名：" + fromUserName + "【" + fromUserId + "】,接收人姓名：" + toUserName + "【" + toUserId + "】");
            return Result.failed( "通知开关关闭，不发送通知");
        }
// 1. 获取对应的appId
//        String appId = ConfigReader.getConfigValue("h4a-config.xml", "passportSSO", "passport", "appID");
//        String hb2012NotifyUrl = ConfigReader.getConfigValue("h4a-config.xml", "passportSSO", "passport", "hb2012NotifyUrl");


        GregorianCalendar calT = new GregorianCalendar();
        calT.setTime(new Date());
        XMLGregorianCalendar gc = null;
        // 封装发送信息
        try {
            // todo 使用了反射 可能会报错
            gc = DatatypeFactory.newInstance().newXMLGregorianCalendar(calT);
            // todo 尝试使用 @Bean注入
            NotifyService notifyService = new NotifyService(NotifyService.WSDL_LOCATION);
            NotifyServiceSoap notifyServiceSoap = notifyService.getNotifyServiceSoap();

            if (!notifyTestSwitch) {
                notifyServiceSoap.sendTasks(appId, appId, TaskLevel.NORMAL, FileEmergency.NONE, TaskStatus.TONG_ZHI, gc, hrefContent, IdWorker.get32UUID(),
                        hb2012NotifyUrl + "/toNotifyPage?detailContent=" + URLEncoder.encode(detailContent, "UTF-8") + "&",
                        fromUserId, fromUserName, toUserId, toUserName);
                logger.info("hb2012:页面详情内容：" + detailContent + ",链接展示内容：" + hrefContent + ",发送人姓名：" + fromUserName + "【" + fromUserId + "】,接收人姓名：" + toUserName + "【" + toUserId + "】");
                return Result.success(Boolean.TRUE, "通知开关开启，发送通知成功");
            } else {
                //"b201f9c9-1030-442e-b9e3-a8659cd416fa" , "李键"
                notifyServiceSoap.sendTasks(appId, appId, TaskLevel.NORMAL, FileEmergency.NONE, TaskStatus.TONG_ZHI, gc, hrefContent, IdWorker.get32UUID(),
                        hb2012NotifyUrl + "/toNotifyPage?detailContent=" + URLEncoder.encode(detailContent, "UTF-8") + "&",
                        fromUserId, fromUserName, defaultToUserId, defaultToUserName);
                logger.info("hb2012:页面详情内容：" + detailContent + ",链接展示内容：" + hrefContent + ",发送人姓名：" + fromUserName + "【" + fromUserId + "】,接收人姓名：" + toUserName + "【" + toUserId + "】");
                return Result.success(Boolean.TRUE, "通知测试开关启动，默认发给" + defaultToUserName);
            }
        } catch (DatatypeConfigurationException | UnsupportedEncodingException e) {
            logger.error("发送通知到HB2012失败：fromUserName:" + fromUserName + " toUserName:" + toUserName + " 内容：" + hrefContent);
            e.printStackTrace();
            return Result.success(Boolean.FALSE, "发送通知到HB2012失败：defaultFromUserName:" + defaultFromUserName + " toUserName:" + toUserName + " 内容：" + hrefContent);
        }
    }

    /**
     * 向HB2012发送待办提醒,默认由官方发送短信
     *
     * @param detailContent 放置到HB2012用户打开通知后的页面显示内容
     * @param hrefContent   提醒对方后，在HB2012上展示的链接内容
     * @param toUserId      接收人的id 对应sys_user 表中的santongyi_user_id
     * @param toUserName    接收人的姓名
     */
    public Result<?> sendMsgToHB2012Default(String detailContent, String hrefContent, String toUserId, String toUserName) {
        System.out.println("hb2012:页面详情内容：" + detailContent + ",链接展示内容：" + hrefContent + ",\n 发送人姓名：" + defaultFromUserName + "【" + defaultFromUserId + "】,\n 接收人姓名：" + toUserName + "【" + toUserId + "】");
        // 如果通知开关关闭，不发送通知
        if (!notifySwitch) {
            logger.info("hb2012:页面详情内容：" + detailContent + ",链接展示内容：" + hrefContent + ",发送人姓名：" + defaultFromUserName + "【" + defaultFromUserId + "】,接收人姓名：" + toUserName + "【" + toUserId + "】");
            return Result.failed( "通知开关关闭，不发送通知");
        }
        // 封装发送信息
        GregorianCalendar calT = new GregorianCalendar();
        calT.setTime(new Date());
        XMLGregorianCalendar gc = null;

        try {
            gc = DatatypeFactory.newInstance().newXMLGregorianCalendar(calT);
            NotifyService notifyService = new NotifyService(NotifyService.WSDL_LOCATION);
            NotifyServiceSoap notifyServiceSoap = notifyService.getNotifyServiceSoap();
            if (!notifyTestSwitch) {
                notifyServiceSoap.sendTasks(appId, appId, TaskLevel.NORMAL, FileEmergency.NONE, TaskStatus.TONG_ZHI, gc, hrefContent, IdWorker.get32UUID(),
                        hb2012NotifyUrl + "/toNotifyPage?detailContent=" + URLEncoder.encode(detailContent, "UTF-8") + "&",
                        defaultFromUserId, defaultFromUserName, toUserId, toUserName);
                logger.info("hb2012:页面详情内容：" + detailContent + ",链接展示内容：" + hrefContent + ",发送人姓名：" + defaultFromUserName + "【" + defaultFromUserId + "】,接收人姓名：" + toUserName + "【" + toUserId + "】");
                return Result.success(Boolean.TRUE, "通知开关开启，发送通知成功");
            } else {
                //"b201f9c9-1030-442e-b9e3-a8659cd416fa" , "李键"
                notifyServiceSoap.sendTasks(appId, appId, TaskLevel.NORMAL, FileEmergency.NONE, TaskStatus.TONG_ZHI, gc, hrefContent, IdWorker.get32UUID(),
                        hb2012NotifyUrl + "/toNotifyPage?detailContent=" + URLEncoder.encode(detailContent, "UTF-8") + "&",
                        defaultFromUserId, defaultFromUserName, defaultToUserId, defaultToUserName);
                logger.info("hb2012:页面详情内容：" + detailContent + ",链接展示内容：" + hrefContent + ",发送人姓名：" + defaultFromUserName + "【" + defaultFromUserId + "】,接收人姓名：" + defaultToUserName + "【" + defaultToUserId + "】");
                return Result.success(Boolean.TRUE, "通知测试开关启动，默认发给" + defaultToUserName);
            }
        } catch (DatatypeConfigurationException | UnsupportedEncodingException e) {
            logger.error("发送通知到HB2012失败：fromUserName:" + defaultFromUserName + " toUserName:" + toUserName + " 内容：" + hrefContent);
            e.printStackTrace();
            return Result.failed("", "发送通知到HB2012失败：fromUserName:" + defaultFromUserName + " toUserName:" + toUserName + " 内容：" + hrefContent);
        }
    }


}
