
package cn.szhg.notice.controller;

import cn.szhg.base.result.ResponseEntity;
import cn.szhg.notice.entity.enums.NotificationStatus;
import cn.szhg.notice.service.CommonService;
import cn.szhg.notice.service.MsgService;
import cn.szhg.notice.service.MsgServiceSoap;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * CommonController 通用接口控制层
 *
 * @author wuchoarun
 * @date 2022-06-13 10:35:08
 */
@RestController
@RequestMapping("/common")
@RequiredArgsConstructor
public class CommonController {

    private final CommonService commonService;
    private final MsgService msgService;
    protected final Logger logger = LoggerFactory.getLogger(getClass());

    /**
     * 向HB2012发送待办提醒
     *
     * @param detailContent 放置到HB2012用户打开通知后的页面显示内容
     * @param hrefContent   提醒对方后，在HB2012上展示的链接内容
     * @param fromUserId    发送人的id，对应sys_user表中的 santongyi_user_id
     * @param fromUserName  发送人的姓名
     * @param toUserId      接收人的id 对应sys_user 表中的santongyi_user_id
     * @param toUserName    接收人的关号
     * @return 发送结果
     */
    @GetMapping("/send")
    public ResponseEntity<?> sendMsg(@RequestParam("detailContent") String detailContent, @RequestParam("hrefContent") String hrefContent,
                             @RequestParam(value = "fromUserId", required = false) String fromUserId, @RequestParam(value = "fromUserName", required = false) String fromUserName,
                             @RequestParam("toUserId") String toUserId, @RequestParam("toUserName") String toUserName) {
        try {
            return ResponseEntity.ok(commonService.sendMsgToHB2012(detailContent, hrefContent, fromUserId, fromUserName, toUserId, toUserName));
        } catch (Exception e) {
            logger.error("发送待办提醒失败", e);
            return ResponseEntity.error(HttpStatus.INTERNAL_SERVER_ERROR, NotificationStatus.SEND_FAILED.getDescription());
        }
    }

    /**
     * 发送自定义短信
     *
     * @param username 用户名
     * @param relUid   相关用户ID
     * @param message  短信内容
     * @return 发送结果
     */
    @GetMapping("/sendCustomSMS")
    public ResponseEntity<Boolean> sendCustomSMS(@RequestParam("username") String username,
                                         @RequestParam("relUid") String relUid,
                                         @RequestParam("message") String message) {
        try {
            logger.info("发送内容为: {}", message);
            MsgServiceSoap msgServiceSoap = msgService.getNotifyServiceSoap();
            msgServiceSoap.sendSMS(username, relUid, message);
            return ResponseEntity.ok(true);
        } catch (Exception e) {
            logger.error("发送短信失败", e);
            return ResponseEntity.error(HttpStatus.INTERNAL_SERVER_ERROR,NotificationStatus.SEND_FAILED.getDescription() );
        }
    }
}
