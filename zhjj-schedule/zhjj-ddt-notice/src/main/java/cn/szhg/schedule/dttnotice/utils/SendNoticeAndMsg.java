package cn.szhg.schedule.dttnotice.utils;


import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.response.data.UserModelCustomInfo;
import cn.szhg.api.admin.service.SysUserDeptFacadeService;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.notice.service.NoticeFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.utils.RemoteCallWrapper;
import cn.szhg.schedule.dttnotice.domain.constant.NoticeConstant;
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


    private final NoticeFacadeService noticeFacadeService;

    private final SysUserDeptFacadeService sysUserDeptFacadeService;

    private final SysUserFacadeService sysUserFacadeService;

    private final UserMapper userMapper;


    public Boolean sendMsg() {
        // 查询 信息数据监督科 人员信息
        MultiResponse<UserInfo> userInfoList = RemoteCallWrapper.call(sysUserDeptFacadeService::getUsersByDeptId, "1912039923256115201");
        if (!userInfoList.getSuccess()) {
            log.info(NoticeConstant.NOTICE_FAIL_FIND);
            return Boolean.FALSE;
        }
        // 转化为 map key：santongyiid value：username
        Map<String, String> userMap = userInfoList.getDatas().stream()
                .filter(i -> Arrays.asList(UserConstant.userNames).contains(i.getUserSantongyiId()))
                .collect(Collectors.toMap(UserInfo::getUserSantongyiId, UserInfo::getUsername));
        // 发送短信 给 信息数据监督科
        userMap.forEach((String relUid, String username) -> {
            log.info("发送了短信至" + relUid + " " + username);
            log.info("内容为:" + "线索推送成功" + "线索推送成功");
            noticeFacadeService.sendH2012Notice(relUid, username, NoticeConstant.NOTICE_SUCCESS_SEND);
            noticeFacadeService.sendMsg(relUid, username, NoticeConstant.NOTICE_SUCCESS_SEND);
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
            // todo 不需要这个了
            /*List<Map<String, String>> notices = userMapper.PrepareNotice(model_code, customs_code);
            List<String> ids = notices.stream()
                    .map(i -> i.get("id"))
                    .toList();

            // 查询用户信息
            MultiResponse<UserInfo> userInfoList = RemoteCallWrapper.call(sysUserFacadeService::getUserInfoByUserIds, ids);
            Map<String, UserInfo> userMap = userInfoList.getDatas().stream()
                    .collect(Collectors.toMap(UserInfo::getUserId, u -> u));
            // 使用交集补充用户信息
            notices = notices.stream()
                    .filter(i -> userMap.containsKey(i.get("id")))
                    .peek(m -> {
                        m.put("username", userMap.get(m.get("id")).getUsername());
                        m.put("santongyiId", userMap.get(m.get("id")).getUserSantongyiId());
                    })
                    .collect(Collectors.toCollection(ArrayList::new));*/
            UserModelCustomInfo userModelCustomInfo = new UserModelCustomInfo();
            userModelCustomInfo.setModelId(model_code);
            userModelCustomInfo.setCustomsCode(customs_code);
            userModelCustomInfo.setStatus(status);
            List<Map<String,String>> notices=RemoteCallWrapper.call(sysUserFacadeService::getUserInfo,userModelCustomInfo);

            /*for(Map<String,String> notice:notices){
                log.info("发送了短信至 {} {}", notice.get("id"), notice.get("name"));
            }*/
            List<String> ids = notices.stream()
                    .map(i -> {
                        Object idObj = i.get("id");
                        return idObj == null ? null : idObj.toString();
                    })
                    .collect(Collectors.toList());


            // 查询用户信息
            MultiResponse<UserInfo> userInfoList = RemoteCallWrapper.call(sysUserFacadeService::getUserInfoByUserIds, ids);
            /*for(UserInfo userInfo:userInfoList.getDatas()){
                log.info("发送了短信至" + userInfo.getUserSantongyiId() + " " + userInfo.getUsername());
            }*/
            Map<String, UserInfo> userMap = userInfoList.getDatas().stream()
                    .collect(Collectors.toMap(UserInfo::getUserId, u -> u));
            // 使用交集补充用户信息
            notices = notices.stream()
                    .filter(i -> userMap.containsKey(i.get("id")))
                    .peek(m -> {
                        m.put("username", userMap.get(m.get("id")).getUsername());
                        m.put("santongyiId", userMap.get(m.get("id")).getUserSantongyiId());
                    })
                    .collect(Collectors.toCollection(ArrayList::new));
            if (notices.isEmpty()) {
                log.info("{} {}: 没有找到人", model_code, customs_code);
                continue;
            }
            // todo
            HashMap<String, String> finalMap = new HashMap<>();
            finalMap.put("santongyiId", "bb93eb63-43fb-4578-89e5-8c4da206e9f5");
            finalMap.put("username", "5398690");

            finalMap.put("name", Optional.of(notices).map(List::getFirst).map(m -> m.get("name")).orElse(""));
            log.info(map.toString());

            notices.add(finalMap);
            for (Map<String, String> notice : notices) {
                String id = notice.get("santongyiId");
                String username = notice.get("username");
                String name = notice.get("name");
                String detailContent = (status.equals("0") ?
                        "智慧纪检提醒您，" + name + "有" + count + "条新线索未处理。" :

                        "智慧大脑系统更新，自动排除" + name + "。线索" + count + "条");
                log.info("发送了通知: 《" + detailContent + "》给" + id + " " + username);
                noticeFacadeService.sendH2012Notice(id, username, detailContent);
            }

        }

    }
}
