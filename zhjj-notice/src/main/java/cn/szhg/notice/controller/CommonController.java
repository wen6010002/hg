
package cn.szhg.notice.controller;

import cn.szhg.notice.result.Result;
import cn.szhg.notice.service.CommonService;
import cn.szhg.notice.service.MsgService;
import cn.szhg.notice.service.MsgServiceSoap;
import lombok.RequiredArgsConstructor;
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
    public Result<?> sendMsg(@RequestParam("detailContent") String detailContent, @RequestParam("hrefContent") String hrefContent,
                             @RequestParam("fromUserId") String fromUserId, @RequestParam("fromUserName") String fromUserName,
                             @RequestParam("toUserId") String toUserId, @RequestParam("toUserName") String toUserName) {
        return commonService.sendMsgToHB2012(detailContent, hrefContent, fromUserId, fromUserName, toUserId, toUserName);
    }

    /**
     * 向HB2012发送待办提醒
     *
     * @param detailContent 放置到HB2012用户打开通知后的页面显示内容
     * @param hrefContent   提醒对方后，在HB2012上展示的链接内容
     * @param toUserId      接收人的id 对应sys_user 表中的santongyi_user_id
     * @param toUserName    接收人的姓名
     * @return 发送结果
     */
    @GetMapping("/sendDefault")
    public Result<?> sendMsgDefault(@RequestParam("detailContent") String detailContent, @RequestParam("hrefContent") String hrefContent,
                                    @RequestParam("toUserId") String toUserId, @RequestParam("toUserName") String toUserName) {
        return commonService.sendMsgToHB2012Default(detailContent, hrefContent, toUserId, toUserName);
    }

    @GetMapping("/sendCode")
    public Result<Boolean> sendMsgCode(String username, String relUid, String code) {
        try {
            // todo 使用log
            System.out.println("发送内容为: " + code);
            // todo 考虑使用spring 来管理
            MsgService msgService = new MsgService(MsgService.WSDL_LOCATION);
            MsgServiceSoap msgServiceSoap = msgService.getNotifyServiceSoap();
            msgServiceSoap.sendSMS(username, relUid, code);
            return Result.success(true);
        } catch (Exception e) {
            e.printStackTrace();
            // todo 不用抛出异常 使用log
            return Result.failed("发送失败");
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
    public Result<Boolean> sendCustomSMS(@RequestParam("username") String username,
                                         @RequestParam("relUid") String relUid,
                                         @RequestParam("message") String message) {
        try {
            // todo 使用log
            System.out.println("发送内容为: " + message);
            MsgService msgService = new MsgService(MsgService.WSDL_LOCATION);
            MsgServiceSoap msgServiceSoap = msgService.getNotifyServiceSoap();
            msgServiceSoap.sendSMS(username, relUid, message);
            return Result.success(true);
        } catch (Exception e) {
            e.printStackTrace();
            // todo
            return Result.failed("发送失败");
        }
    }
}
