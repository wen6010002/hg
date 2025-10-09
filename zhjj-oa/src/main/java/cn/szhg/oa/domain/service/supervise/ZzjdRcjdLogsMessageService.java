package cn.szhg.oa.domain.service.supervise;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.oa.domain.entity.supervise.ZzjdRcjdLogsMessage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 政治监督-日志信息表服务接口
 */
public interface ZzjdRcjdLogsMessageService extends IService<ZzjdRcjdLogsMessage> {

    /**
     * 根据文件立项获取日常监督-监督报告的数量
     */
    Integer getRcjdLogsMessageReportNumByFileType(String fileType, String groupName, String unitName, TimeCondition timeCondition);

    /**
     * 获取日常监督-监督报告的数量
     */
    Integer getRcjdLogsMessageReportNum(String groupName, String unitName, TimeCondition timeCondition,String supervisionTypeCode);

}