package cn.szhg.notice.infrastructure.feign.clients;


import cn.szhg.notice.result.Result;
import cn.szhg.notice.log.LogContentAnnotation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

// todo  淘汰 open feign

@FeignClient("zhjj-msg")
public interface MsgFeignClient {

    @GetMapping("/common/sendCode")
    @LogContentAnnotation(content = "发送短信")
    Result<Boolean> sendMsgCode(@RequestParam("username")String username, @RequestParam("relUid")String relUid, @RequestParam("code") String code);


    @GetMapping("/common/sendDefault")
    @LogContentAnnotation(content = "发送通知")
    Result<Boolean> sendNotice(@RequestParam("detailContent")String detailContent, @RequestParam("hrefContent")String hrefContent,
                               @RequestParam("toUserId") String toUserId, @RequestParam("toUserName") String toUserName);
}
