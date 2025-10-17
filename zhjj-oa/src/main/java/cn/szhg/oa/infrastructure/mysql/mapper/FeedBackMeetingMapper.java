package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.oa.domain.entity.xczg.FeedBackMeeting;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 巡察整改反馈会议表 Mapper接口
 * @author zhoujx
 * @since 2025-9-15
 */
@Mapper
public interface FeedBackMeetingMapper extends BaseMapper<FeedBackMeeting> {
}
