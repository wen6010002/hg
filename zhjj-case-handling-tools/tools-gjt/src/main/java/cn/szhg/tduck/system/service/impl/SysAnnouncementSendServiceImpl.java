package cn.szhg.tduck.system.service.impl;

import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.system.entity.SysAnnounceSendEntity;
import cn.szhg.tduck.system.service.SysAnnouncementSendService;
import cn.szhg.tduck.system.vo.AnnouncementSendVO;
import cn.szhg.tduck.system.vo.UnReadAnnouncementVO;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 通知公告服务
 *
 * @author tduck
 */
@Service
public class SysAnnouncementSendServiceImpl implements SysAnnouncementSendService {
    @Override
    public Page<AnnouncementSendVO> getMyAnnouncementSendPage(Page<AnnouncementSendVO> page, AnnouncementSendVO announcementSendModel) {
        return null;
    }

    @Override
    public Result<List<UnReadAnnouncementVO>> getUnReadAnnouncementList() {
        return null;
    }

    @Override
    public Result<List<UnReadAnnouncementVO>> getMyCanReadAnnouncementList() {
        return null;
    }

    @Override
    public Result<Map<String, Object>> getAnnounceNotice() {
        return null;
    }

    @Override
    public boolean saveBatch(Collection<SysAnnounceSendEntity> entityList, int batchSize) {
        return false;
    }

    @Override
    public boolean saveOrUpdateBatch(Collection<SysAnnounceSendEntity> entityList, int batchSize) {
        return false;
    }

    @Override
    public boolean updateBatchById(Collection<SysAnnounceSendEntity> entityList, int batchSize) {
        return false;
    }

    @Override
    public boolean saveOrUpdate(SysAnnounceSendEntity entity) {
        return false;
    }

    @Override
    public SysAnnounceSendEntity getOne(Wrapper<SysAnnounceSendEntity> queryWrapper, boolean throwEx) {
        return null;
    }

    @Override
    public Optional<SysAnnounceSendEntity> getOneOpt(Wrapper<SysAnnounceSendEntity> queryWrapper, boolean throwEx) {
        return Optional.empty();
    }

    @Override
    public Map<String, Object> getMap(Wrapper<SysAnnounceSendEntity> queryWrapper) {
        return Map.of();
    }

    @Override
    public <V> V getObj(Wrapper<SysAnnounceSendEntity> queryWrapper, Function<? super Object, V> mapper) {
        return null;
    }

    @Override
    public BaseMapper<SysAnnounceSendEntity> getBaseMapper() {
        return null;
    }

    @Override
    public Class<SysAnnounceSendEntity> getEntityClass() {
        return null;
    }

//    @Resource
//    private SysAnnouncementSendMapper sysAnnouncementSendMapper;
//    @Resource
//    private SysAnnouncementService sysAnnouncementService;
//
//
//    @Override
//    public Page<AnnouncementSendVO> getMyAnnouncementSendPage(Page<AnnouncementSendVO> page, AnnouncementSendVO announcementSendModel) {
//        return page.setRecords(sysAnnouncementSendMapper.selectMyAnnouncementSendList(page, announcementSendModel));
//    }
//
//    @Override
//    public Result<List<UnReadAnnouncementVO>> getUnReadAnnouncementList() {
//        String userId = SecurityUtils.getUserId();
//        List<UnReadAnnouncementVO> announcementList = baseMapper.selectUnReadAnnouncementList(userId, null);
//        return Result.success(announcementList);
//    }
//
//    @Override
//    public Result<List<UnReadAnnouncementVO>>  getMyCanReadAnnouncementList() {
//        String userId = SecurityUtils.getUserId();
//        List<UnReadAnnouncementVO> announcementList = baseMapper.selectMyCanReadAnnouncementList(userId);
//        return Result.success(announcementList);
//    }
//
//    @Override
//    public Result<Map<String, Object>> getAnnounceNotice() {
//        String userId = SecurityUtils.getUserId();
//        // 将接受人为全部用户的消息查询出来 插入到消息读表中 避免发送时一次插入多条数据
//        LambdaQueryWrapper<SysAnnounceEntity> querySaWrapper = new LambdaQueryWrapper<>();
//        querySaWrapper.eq(SysAnnounceEntity::getMsgType, SysAnnounceEntity.MsgTypeEnum.ALL);
//        querySaWrapper.eq(SysAnnounceEntity::getDelFlag, "0");
//        querySaWrapper.eq(SysAnnounceEntity::getSendStatus, SysAnnounceEntity.SendStatusEnum.HAS_SEND);
//        //新注册用户不看结束通知
//        querySaWrapper.ge(SysAnnounceEntity::getEndTime, SecurityUtils.getLoginUser().getUser().getCreateTime());
//        // 避免插入重复数据
//        querySaWrapper.notInSql(SysAnnounceEntity::getId, "select annt_id from sys_announcement_send where user_id=" + userId);
//        List<SysAnnounceEntity> announcements = sysAnnouncementService.list(querySaWrapper);
//        if (announcements.size() > 0) {
//            // 插入到消息读表中
//            List<SysAnnounceSendEntity> announcementSendList = announcements.stream().map(announcement -> {
//                LambdaQueryWrapper<SysAnnounceSendEntity> query = new LambdaQueryWrapper<>();
//                query.eq(SysAnnounceSendEntity::getAnntId, announcement.getId());
//                query.eq(SysAnnounceSendEntity::getUserId, userId);
//                SysAnnounceSendEntity one = this.getOne(query);
//                if (null == one) {
//                    SysAnnounceSendEntity announcementSend = new SysAnnounceSendEntity();
//                    announcementSend.setAnntId(announcement.getId());
//                    announcementSend.setUserId(userId);
//                    announcementSend.setReadFlag("0");
//                    return announcementSend;
//                }
//                return null;
//            }).collect(Collectors.toList());
//            this.saveBatch(announcementSendList);
//        }
//        // 2.查询用户未读的系统消息
//        //通知公告消息
//        List<UnReadAnnouncementVO> anntMsgList = baseMapper.selectUnReadAnnouncementList(userId, SysAnnounceEntity.MsgCategoryEnum.NOTICE.getValue());
//        //系统消息
//        List<UnReadAnnouncementVO> sysMsgList = baseMapper.selectUnReadAnnouncementList(userId, SysAnnounceEntity.MsgCategoryEnum.SYSTEM.getValue());
//        Map<String, Object> sysMsgMap = new HashMap<>(16);
//        sysMsgMap.put("sysMsgList", sysMsgList);
//        sysMsgMap.put("sysMsgTotal", sysMsgList.size());
//        sysMsgMap.put("anntMsgList", anntMsgList);
//        sysMsgMap.put("anntMsgTotal", anntMsgList.size());
//        return Result.success(sysMsgMap);
//    }

}
