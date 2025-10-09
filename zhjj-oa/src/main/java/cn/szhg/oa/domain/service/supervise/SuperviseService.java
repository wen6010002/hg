package cn.szhg.oa.domain.service.supervise;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.SupervisionStatsVO;
import cn.szhg.api.oa.response.data.supervise.XsxcVO;

import java.util.List;

/**
 * 监督查询服务接口
 */
public interface SuperviseService {

    /**
     * 获取整改任务落实的列表
     */
    List<XsxcVO> listRectification(TimeCondition timeCondition, List<String> deptAndChildrenIds);

    /**
     * 获取监督工作日志的列表
     */
    List<XsxcVO> listSuperviseLog(TimeCondition timeCondition, List<String> deptAndChildrenIds);

    /**
     * 获取量化评估打分列表
     */
    List<XsxcVO> listExamine(TimeCondition timeCondition, List<String> deptAndChildrenIds);

    /**
     * 获取监督工作统计数据
     *
     * @param unitName      单位名称
     * @param timeCondition 时间条件
     * @return 监督工作统计数据
     */
    SupervisionStatsVO getSupervisionStats(String unitName, TimeCondition timeCondition);

}