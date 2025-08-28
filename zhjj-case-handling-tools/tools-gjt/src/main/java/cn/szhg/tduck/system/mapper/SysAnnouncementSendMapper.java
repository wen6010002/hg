//package cn.szhg.tduck.system.mapper;
//
//import cn.szhg.tduck.system.entity.SysAnnounceSendEntity;
//import cn.szhg.tduck.system.vo.AnnouncementSendVO;
//import cn.szhg.tduck.system.vo.UnReadAnnouncementVO;
//import com.baomidou.mybatisplus.core.mapper.BaseMapper;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//
//import org.apache.ibatis.annotations.Mapper;
//import org.apache.ibatis.annotations.Param;
//
//import java.util.List;
//
///**
// * 通知公告
// *
// * @author tduck
// */
//
//
//public interface SysAnnouncementSendMapper extends BaseMapper<SysAnnounceSendEntity> {
//
//    /**
//     * 分页获取我的消息
//     *
//     * @param page                  分页条件
//     * @param announcementSendModel 查询条件
//     * @return 消息分页
//     */
//    List<AnnouncementSendVO> selectMyAnnouncementSendList(Page<AnnouncementSendVO> page, @Param("announcementSendModel") AnnouncementSendVO announcementSendModel);
//
//    /**
//     * 查询我未读消息列表
//     * @param userId 用户id
//     * @param msgCategory  消息类型
//     * @return 未读消息列表
//     */
//    List<UnReadAnnouncementVO> selectUnReadAnnouncementList(@Param("userId") String userId, @Param("msgCategory") String msgCategory);
//
//    /**
//     * 查询我可以读的最近10条消息列表
//     * @param userId 用户id
//     * @return 未读消息列表
//     */
//    List<UnReadAnnouncementVO> selectMyCanReadAnnouncementList(@Param("userId") String userId);
//
//}
