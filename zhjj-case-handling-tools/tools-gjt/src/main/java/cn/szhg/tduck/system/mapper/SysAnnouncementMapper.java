//package cn.szhg.tduck.system.mapper;
//
//import cn.szhg.tduck.system.entity.SysAnnounceEntity;
//import com.baomidou.mybatisplus.core.mapper.BaseMapper;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//
//import org.apache.ibatis.annotations.Mapper;
//import org.apache.ibatis.annotations.Param;
//import org.apache.ibatis.annotations.Select;
//
//import java.util.List;
//
///**
// * 通知公告
// *
// * @author tduck
// */
//
//public interface SysAnnouncementMapper extends BaseMapper<SysAnnounceEntity> {
//
//    /**
//     * 获取通知公告列表 （未使用）
//     *
//     * @param page        分页
//     * @param userId      用户id
//     * @param msgCategory 消息类型
//     * @return 通知公告列表
//     */
//    @Select("  select * from sys_announcement " +
//            " where send_status = '2' " +
//            "  and del_flag = '0' " +
//            "  and msg_category = #{msgCategory} " +
//            "  and id IN ( select annt_id from sys_announcement_send where user_id = #{userId} and read_flag = '0') " +
//            "  order by create_time DESC")
//    List<SysAnnounceEntity> selectSysCementListByUserId(Page<SysAnnounceEntity> page, @Param("userId") String userId, @Param("msgCategory") String msgCategory);
//
//}
