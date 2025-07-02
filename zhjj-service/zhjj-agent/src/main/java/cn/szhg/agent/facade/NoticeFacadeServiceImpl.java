package cn.szhg.agent.facade;

import cn.szhg.agent.entity.enums.FileEmergency;
import cn.szhg.agent.entity.enums.TaskLevel;
import cn.szhg.agent.entity.enums.TaskStatus;
import cn.szhg.agent.service.H4AService.MsgService;
import cn.szhg.agent.service.H4AService.NotifyService;
import cn.szhg.agent.service.H4AService.NotifyServiceSoap;
import cn.szhg.agent.service.H4AService.MsgServiceSoap;
import cn.szhg.api.notice.service.NoticeFacadeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;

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
public class NoticeFacadeServiceImpl implements NoticeFacadeService {

    private final NotifyService notifyService;

    private final MsgService msgService;
    /**
     * 获取对应的appId
     */
    @Value("${h4a.config.appID}")
    private String appId;
    @Value("${h4a.config.hb2012NotifyUrl}")
    private String hb2012NotifyUrl;

    /**
     * 向HB2012发送待办提醒
     *
     * @param toUserSanTongYiId 发送给关员的三统一id
     * @param toCustomsCode     发送给关员的关号
     * @param message           通知内容
     */

    @Override
    public Boolean sendH2012Notice(String toUserSanTongYiId, String toCustomsCode, String message) {

        log.info("sendH2012Notice 发送给用户【{}】id为【{}】发送内容为: {}", toCustomsCode, toUserSanTongYiId, message);
        try {
            GregorianCalendar calT = new GregorianCalendar();
            calT.setTime(new Date());
            XMLGregorianCalendar gc = DatatypeFactory.newInstance().newXMLGregorianCalendar(calT);
            NotifyServiceSoap notifyServiceSoap = notifyService.getNotifyServiceSoap();
            notifyServiceSoap.sendTasks(appId, appId, TaskLevel.NORMAL, FileEmergency.NONE, TaskStatus.TONG_ZHI, gc, message, IdWorker.get32UUID(),
                    hb2012NotifyUrl + "/toNotifyPage?detailContent=" + URLEncoder.encode(message, "UTF-8") + "&",
                    "", "", toUserSanTongYiId, toCustomsCode);
            return Boolean.TRUE;
        } catch (Exception e) {
            log.error("发送短信失败：{}", e.getMessage());
            return Boolean.FALSE;
        }
    }

    @Override
    public Boolean sendMsg(String toUserSanTongYiId, String toCustomsCode, String message) {
        log.info("sendMsg 发送给用户【{}】id为【{}】发送内容为: {}", toCustomsCode, toUserSanTongYiId, message);
        try {
            MsgServiceSoap msgServiceSoap = msgService.getNotifyServiceSoap();
            msgServiceSoap.sendSMS(toCustomsCode, toUserSanTongYiId, message);
            return Boolean.TRUE;
        } catch (Exception e) {
            log.error("发送短信失败：{}", e.getMessage());
            return Boolean.FALSE;
        }
    }
}
