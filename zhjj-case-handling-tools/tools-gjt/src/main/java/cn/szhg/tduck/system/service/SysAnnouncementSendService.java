//package cn.szhg.tduck.system.service;
//
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.system.entity.SysAnnounceSendEntity;
//import cn.szhg.tduck.system.vo.AnnouncementSendVO;
//import cn.szhg.tduck.system.vo.UnReadAnnouncementVO;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.baomidou.mybatisplus.extension.service.IService;
//
//
//import java.util.List;
//import java.util.Map;
//
///**
// * 通知公告服务
// *
// * @author tduck
// */
//public interface SysAnnouncementSendService extends IService<SysAnnounceSendEntity> {
//
//    /**
//     * 查询我的全部消息
//     *
//     * @param page                  分页条件
//     * @param announcementSendModel 查询条件
//     * @return 消息分页
//     */
//    Page<AnnouncementSendVO> getMyAnnouncementSendPage(Page<AnnouncementSendVO> page, AnnouncementSendVO announcementSendModel);
//
//    /**
//     * 查询我未读消息列表
//     * @return 未读消息列表
//     */
//    Result<List<UnReadAnnouncementVO>> getUnReadAnnouncementList();
//
//    /**
//     * 查询我可以读的最近10条消息列表
//     * @return 未读消息列表
//     */
//    Result<List<UnReadAnnouncementVO>>  getMyCanReadAnnouncementList();
//
//    /**
//     * 查询我的消息列表 (消息类型)
//     * @return 消息列表
//     */
//    Result<Map<String, Object>> getAnnounceNotice();
//
//}
