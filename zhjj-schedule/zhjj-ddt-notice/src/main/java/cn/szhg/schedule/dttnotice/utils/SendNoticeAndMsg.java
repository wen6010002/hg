package cn.szhg.schedule.dttnotice.utils;


import cn.szhg.api.notice.service.NoticeFacadeService;
import cn.szhg.schedule.dttnotice.domain.constant.UserConstant;
import cn.szhg.schedule.dttnotice.infrastructure.mysql.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;


@Component
@Slf4j
@RequiredArgsConstructor
public class SendNoticeAndMsg {

    @DubboReference(version = "1.0.0")
    private NoticeFacadeService noticeFacadeService;

    private final UserMapper userMapper;


    public Boolean sendMsg() {
        // 查询 信息数据监督科 人员信息
        List<Map<String, String>> peopleList = userMapper.queryXinxiShuJuJianDuKePeople();
        // 转化为 map key：santongyiid value：username

        Map<String, String> peopleMap = peopleList.stream().filter(i -> Arrays.asList(UserConstant.userNames).contains(i.get("id")))
                .collect(Collectors.toMap(map -> map.get("id"), map -> map.get("username")));
        // 发送短信 给 信息数据监督科
        peopleMap.forEach((String relUid, String username) -> {
            log.info("发送了短信至" + relUid + " " + username);
            log.info("内容为:" + "线索推送成功" + "线索推送成功");
            noticeFacadeService.sendH2012Notice(relUid, username, "智慧纪检：线索推送成功");
            noticeFacadeService.sendMsg(relUid, username, "智慧纪检：线索推送成功");
//            msgFeignClient.sendMsgCode(username, relUid, "智慧纪检：线索推送成功");
//            msgFeignClient.sendNotice("线索推送成功", "线索推送成功", relUid, username);
        });

        return Boolean.TRUE;
    }


    /**
     * @Parm mapResult
     */
    public void sendNotice(List<Map<String, String>> mapResult) {
        // 遍历模型
        for (Map<String, String> map : mapResult) {
            String model_code = map.get("model_code");
            String count = String.valueOf(map.get("count"));
            String customs_code = String.valueOf(map.get("customs_code"));
            String status = String.valueOf(map.get("status"));
            // 查询需要通知的人
            log.info("查询需要通知的人");
            List<Map<String, String>> notices = userMapper.PrepareNotice(model_code, customs_code);
            HashMap<String, String> finalMap = new HashMap<>();
            finalMap.put("id", "bb93eb63-43fb-4578-89e5-8c4da206e9f5");
            finalMap.put("username", "5398690");
            finalMap.put("name", notices.get(0).get("name"));
            log.info(map.toString());
            // 发通知
            if (notices.isEmpty()) {
                log.info("{} {}: 没有需要发送的通知", model_code, customs_code);
                continue;
            }
            notices.add(finalMap);
            for (Map<String, String> notice : notices) {
                String id = notice.get("id");
                String username = notice.get("username");
                String name = notice.get("name");
                String detailContent = (status.equals("0") ?
                        "智慧纪检提醒您，" + name + "有" + count + "条新线索未处理。" :
                        "智慧大脑系统更新，自动排除" + name + "。线索" + count + "条");
                log.info("发送了通知: 《" + detailContent + "》给" + id + " " + username);
                //msgFeignClient.sendNotice(detailContent, detailContent, id, username);
                noticeFacadeService.sendH2012Notice(id, username, detailContent);
            }
        }

    }
}
