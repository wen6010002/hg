package cn.szhg.schedule.dttnotice.utils;


import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.response.data.UserModelCustomInfo;
import cn.szhg.api.admin.service.SysUserDeptFacadeService;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.notice.service.NoticeFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.utils.RemoteCallWrapper;
import cn.szhg.schedule.dttnotice.domain.NoticeMsg;
import cn.szhg.schedule.dttnotice.domain.NoticeResult;
import cn.szhg.schedule.dttnotice.domain.constant.NoticeConstant;
import cn.szhg.schedule.dttnotice.domain.constant.UserConstant;
import cn.szhg.schedule.dttnotice.infrastructure.mysql.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.checkerframework.checker.units.qual.N;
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

    public List<NoticeMsg> genrerateNoticeMsg(List<Map<String, String>> mapResult) {
        List<NoticeMsg> noticeMsgList = new ArrayList<>();
        for (Map<String, String> map : mapResult) {
            String model_code = map.get("model_code");
            String count = String.valueOf(map.get("count"));
            String customs_code = String.valueOf(map.get("customs_code"));
            String status = String.valueOf(map.get("status"));
            // 查询需要通知的人
            log.info("查询需要通知的人");

            UserModelCustomInfo userModelCustomInfo = new UserModelCustomInfo();
            userModelCustomInfo.setModelId(model_code);
            userModelCustomInfo.setCustomsCode(customs_code);
            userModelCustomInfo.setStatus(status);
            List<Map<String, String>> notices = RemoteCallWrapper.call(sysUserFacadeService::getUserInfo, userModelCustomInfo);
            if (notices == null || notices.isEmpty()) {
                log.info("无模型信息，没有找到人");
                continue;
            }
            String modelName = Optional.of(notices).map(List::getFirst).map(m -> m.get("name")).orElse("无");
            List<String> userIds = notices.stream()
                    .map(i -> {
                        Object idObj = i.get("id");
                        return idObj == null ? null : idObj.toString();
                    })
                    .collect(Collectors.toList());

            // 查询用户信息
            MultiResponse<UserInfo> userInfoList = RemoteCallWrapper.call(sysUserFacadeService::getUserInfoByUserIds, userIds);
            /*for(UserInfo userInfo:userInfoList.getDatas()){
                log.info("发送了短信至" + userInfo.getUserSantongyiId() + " " + userInfo.getUsername());
            }*/
            Map<String, UserInfo> userMap = userInfoList.getDatas().stream()
                    .collect(Collectors.toMap(UserInfo::getUserId, u -> u));
            // 使用交集补充用户信息
            notices = notices.stream()
                    .filter(i -> {
                        Object id = i.get("id");
                        return id != null && userMap.containsKey(id.toString());
                    })
                    .map(m -> {
                        Map<String, String> newMap = new HashMap<>(m); // 保留原数据
                        Object id = m.get("id");
                        UserInfo user = userMap.get(id.toString());

                        if (user != null) {
                            newMap.put("username", user.getUsername());
                            newMap.put("santongyiId", user.getUserSantongyiId());
                        }
                        return newMap;
                    }).collect(Collectors.toList());

            if (notices.isEmpty()) {
                log.info("{} {}: 没有找到人", model_code, customs_code);
                continue;
            }
            // 默认通知第一个
            HashMap<String, String> finalMap = new HashMap<>();
            finalMap.put("santongyiId", "bb93eb63-43fb-4578-89e5-8c4da206e9f5");
            finalMap.put("username", "5398690");

            finalMap.put("name", Optional.of(notices).map(List::getFirst).map(m -> m.get("name")).orElse(""));
            log.info(map.toString());

            notices.add(finalMap);

            NoticeMsg noticeMsg = new NoticeMsg();
            noticeMsg.setCustomsCode(customs_code);
            noticeMsg.setCount(count);
            noticeMsg.setStatus(status);
            noticeMsg.setModelCode(model_code);
            noticeMsg.setNotices(notices);
            noticeMsg.setModelName(modelName);
            noticeMsgList.add(noticeMsg);
        }
        return noticeMsgList;
    }

    /**
     * 查询 信息数据监督科 人员信息
     *
     * @return map key：santongyiid value：username
     */
    public Map<String, String> getXinXiJianDUKeUser() {
        // 查询 信息数据监督科 人员信息
        MultiResponse<UserInfo> userInfoList = RemoteCallWrapper.call(sysUserDeptFacadeService::getUsersByDeptId, "1912039923256115201");
        if (!userInfoList.getSuccess()) {
            log.info(NoticeConstant.NOTICE_FAIL_FIND);
            return null;
        }
        // 转化为 map key：santongyiid value：username
        return userInfoList.getDatas().stream()
                .filter(i -> Arrays.asList(UserConstant.userNames).contains(i.getUserSantongyiId()))
                .collect(Collectors.toMap(UserInfo::getUserSantongyiId, UserInfo::getUsername));
    }

    /**
     * 发送通知
     */
    public NoticeResult sendNotice(List<NoticeMsg> noticeMsgList) {
        // 遍历模型
        Set<String> sendedUsers = new HashSet<>();
        Integer totalCount = 0;
        for (NoticeMsg noticeMsg : noticeMsgList) {
            String status = noticeMsg.getStatus();
            String count = noticeMsg.getCount();
            String modeName = noticeMsg.getModelName();
            List<Map<String, String>> notices = noticeMsg.getNotices();
            for (Map<String, String> notice : notices) {
                String id = notice.get("santongyiId");
                String username = notice.get("username");
                String name = notice.get("name");
                String detailContent = ("0".equals(status) ?
                        "智慧纪检提醒您，" + name + "有" + count + "条新线索未处理。" :
                        "智慧大脑系统更新，自动排除" + name + "。线索" + count + "条");
                log.info("发送了通知: 《" + detailContent + "》给" + id + " " + username);
                Boolean b = noticeFacadeService.sendH2012Notice(id, username, detailContent);
                if (!b) {
                    log.error("发送通知失败: 《{}》给{} {}", detailContent, id, username);
                } else {
                    // 发送成功，添加已发送用户id
                    sendedUsers.add(id);
                    totalCount++;
                }
            }
        }
        return new NoticeResult(sendedUsers, totalCount);

    }


    public Boolean sendMsg(NoticeResult noticeResult) {
        // 获取信息数据监督科人员信息
        Map<String, String> userMap = getXinXiJianDUKeUser();
        // 获取所有已发送的用户id
        Set<String> allSendedUserIds = noticeResult.getSendedUserIds();
        Integer totalCount = noticeResult.getNoticeCount();

        String noticeTxt = "今日通知代办" + totalCount + " 条" + "\n";
        ;
        log.info("发送短信给信息数据监督科:{}", noticeTxt);
        // 发送短信 给 信息数据监督科
        userMap.forEach((String relUid, String username) -> {
            if (allSendedUserIds.contains(relUid)) {
                log.info("发送了短信至" + relUid + " " + username);
                log.info("内容为:" + "线索推送成功" + "线索推送成功");
                StringBuilder sb = new StringBuilder();
                sb.append(NoticeConstant.NOTICE_SUCCESS_SEND).append("\n").append(noticeTxt);
                noticeFacadeService.sendMsg(relUid, username, sb.toString());
                noticeFacadeService.sendH2012Notice(relUid, username, sb.toString());
            } else {
                log.error("因推送通知失败，不推送线索给{} {}", relUid, username);
            }
        });

        return Boolean.TRUE;
    }
}
