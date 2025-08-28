//package cn.szhg.tduck.system.service.impl;
//
//import cn.hutool.core.util.StrUtil;
//import cn.szhg.tduck.system.entity.SysAnnounceEntity;
//import cn.szhg.tduck.system.entity.SysAnnounceSendEntity;
//import cn.szhg.tduck.system.mapper.SysAnnouncementMapper;
//import cn.szhg.tduck.system.mapper.SysAnnouncementSendMapper;
//import cn.szhg.tduck.system.service.SysAnnouncementService;
//import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//
//import jakarta.annotation.Resource;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.time.LocalDateTime;
//import java.util.Arrays;
//import java.util.Collection;
//import java.util.List;
//
///**
// * 通知公告
// *
// * @author tduck
// */
//@Service
//public class SysAnnouncementServiceImpl extends ServiceImpl<SysAnnouncementMapper, SysAnnounceEntity> implements SysAnnouncementService {
//
//    @Resource
//    private SysAnnouncementMapper sysAnnouncementMapper;
//
//    @Resource
//    private SysAnnouncementSendMapper sysAnnouncementSendMapper;
//
//    @Transactional(rollbackFor = Exception.class)
//    @Override
//    public void saveAnnouncement(SysAnnounceEntity sysAnnouncement) {
//        if (sysAnnouncement.getMsgType().equals(SysAnnounceEntity.MsgTypeEnum.ALL)) {
//            sysAnnouncementMapper.insert(sysAnnouncement);
//        } else {
//            // 1.插入通告表记录
//            sysAnnouncementMapper.insert(sysAnnouncement);
//            // 2.插入用户通告阅读标记表记录
//            String[] userIds = sysAnnouncement.getUserIds().split(",");
//            String anntId = sysAnnouncement.getId();
//            LocalDateTime refDate = LocalDateTime.now();
//            for (String userId : userIds) {
//                SysAnnounceSendEntity announcementSend = new SysAnnounceSendEntity();
//                announcementSend.setAnntId(anntId);
//                announcementSend.setUserId(userId);
//                announcementSend.setReadFlag("0");
//                announcementSend.setReadTime(refDate);
//                sysAnnouncementSendMapper.insert(announcementSend);
//            }
//        }
//    }
//
//    /**
//     * 编辑消息信息
//     */
//    @Transactional(rollbackFor = Exception.class)
//    @Override
//    public boolean updateAnnouncement(SysAnnounceEntity sysAnnouncement) {
//        // 1.更新系统信息表数据
//        sysAnnouncementMapper.updateById(sysAnnouncement);
//        String userId = sysAnnouncement.getUserIds();
//        if (StrUtil.isNotEmpty(userId) && sysAnnouncement.getMsgType().equals(SysAnnounceEntity.MsgTypeEnum.USER)) {
//            // 2.补充新的通知用户数据
//            String[] userIds = sysAnnouncement.getUserIds().split(",");
//            String anntId = sysAnnouncement.getId();
//            LocalDateTime refDate = LocalDateTime.now();
//            for (String id : userIds) {
//                LambdaQueryWrapper<SysAnnounceSendEntity> queryWrapper = new LambdaQueryWrapper<>();
//                queryWrapper.eq(SysAnnounceSendEntity::getAnntId, anntId);
//                queryWrapper.eq(SysAnnounceSendEntity::getUserId, id);
//                List<SysAnnounceSendEntity> announcementSends = sysAnnouncementSendMapper.selectList(queryWrapper);
//                if (announcementSends.isEmpty()) {
//                    SysAnnounceSendEntity announcementSend = new SysAnnounceSendEntity();
//                    announcementSend.setAnntId(anntId);
//                    announcementSend.setUserId(id);
//                    announcementSend.setReadFlag("0");
//                    announcementSend.setReadTime(refDate);
//                    sysAnnouncementSendMapper.insert(announcementSend);
//                }
//            }
//            // 3. 删除多余通知用户数据
//            Collection<String> delUserIds = Arrays.asList(userIds);
//            LambdaQueryWrapper<SysAnnounceSendEntity> queryWrapper = new LambdaQueryWrapper<SysAnnounceSendEntity>();
//            queryWrapper.notIn(SysAnnounceSendEntity::getUserId, delUserIds);
//            queryWrapper.eq(SysAnnounceSendEntity::getAnntId, anntId);
//            sysAnnouncementSendMapper.delete(queryWrapper);
//        }
//        return true;
//    }
//
//    /**
//     * 流程执行完成保存消息通知
//     *
//     * @param title      消息标题
//     * @param msgContent 消息内容
//     */
//    @Override
//    public void saveSysAnnouncement(String title, String msgContent) {
//        SysAnnounceEntity announcement = new SysAnnounceEntity();
//        announcement.setTitle(title);
//        announcement.setMsgContent(msgContent);
//        announcement.setSender("Tduck");
//        announcement.setPriority(SysAnnounceEntity.PriorityEnum.PRIORITY_L);
//        announcement.setMsgType(SysAnnounceEntity.MsgTypeEnum.ALL);
//        announcement.setSendStatus(SysAnnounceEntity.SendStatusEnum.HAS_SEND);
//        announcement.setSendTime(LocalDateTime.now());
//        sysAnnouncementMapper.insert(announcement);
//    }
//
//
//}
