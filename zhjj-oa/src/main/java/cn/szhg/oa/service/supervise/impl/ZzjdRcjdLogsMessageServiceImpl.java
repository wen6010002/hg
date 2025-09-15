package cn.szhg.oa.service.supervise.impl;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.CountStatisticsVO;
import cn.szhg.oa.domain.entity.supervise.ZzjdRcjdLogsMessage;
import cn.szhg.oa.infrastructure.mysql.mapper.ZzjdRcjdLogsMessageMapper;
import cn.szhg.oa.service.supervise.ZzjdRcjdLogsMessageService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 政治监督-日志信息表服务实现
 */
@Service
public class ZzjdRcjdLogsMessageServiceImpl extends ServiceImpl<ZzjdRcjdLogsMessageMapper, ZzjdRcjdLogsMessage> implements ZzjdRcjdLogsMessageService {

    @Override
    public Integer getRcjdLogsMessageReportNumByFileType(String fileType, String groupName, String unitName, TimeCondition timeCondition) {
        return baseMapper.getRcjdLogsMessageReportNumByFileType(fileType, groupName, unitName, timeCondition);
    }

    @Override
    public List<CountStatisticsVO> getRcjdLogsMessageReportNum(String groupName, String unitName, TimeCondition timeCondition) {
        return baseMapper.getRcjdLogsMessageReportNum(groupName, unitName, timeCondition);
    }

}