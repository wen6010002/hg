package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.CountStatisticsVO;
import cn.szhg.oa.domain.entity.supervise.ZzjdRcjdLogsMessage;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 政治监督-日志信息表 Mapper 接口
 */
@Mapper
public interface ZzjdRcjdLogsMessageMapper extends BaseMapper<ZzjdRcjdLogsMessage> {

    /**
     * 根据文件立项获取日常监督-监督报告的数量
     */
    Integer getRcjdLogsMessageReportNumByFileType(@Param("fileType") String fileType,
                                                 @Param("groupName") String groupName,
                                                 @Param("unitName") String unitName,
                                                 @Param("timeCondition") TimeCondition timeCondition);

    /**
     * 获取日常监督-监督报告的数量（按类型分组）
     */
    List<CountStatisticsVO> getRcjdLogsMessageReportNum(@Param("groupName") String groupName,
                                                        @Param("unitName") String unitName,
                                                        @Param("timeCondition") TimeCondition timeCondition);

}