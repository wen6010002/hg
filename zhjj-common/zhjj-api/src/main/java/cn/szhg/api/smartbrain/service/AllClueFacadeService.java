package cn.szhg.api.smartbrain.service;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.smartbrain.request.TraceRequest;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.api.smartbrain.vo.AbnormalCluesVo;
import cn.szhg.api.smartbrain.vo.AllCluesOverviewVo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;

/**
 * 线索模块门面接口
 */
public interface AllClueFacadeService {

    /**
     * 根据表名统计异常数据数量
     */
    SingleResponse<Integer> getAbnormalClueSumByTableName(String tableName, String customCode, TimeCondition timeCondition);

    /**
     * 根据状态统计all_clue数据
     */
    SingleResponse<Integer> getCountClueByStatus(String customCode, String status, TimeCondition timeCondition);

    /**
     * 获取all_clue列表
     */
    MultiResponse<AllClueInfo> getCustomClueList(TraceRequest request);

    /**
     * 给画像大屏提供疑似异常线索数量
     */
    SingleResponse<AbnormalCluesVo> getAbnormalClueSumByCustoms(String customCode);


    /**
     * 给画像提供各个模型三级页面
     */
    SingleResponse<AllCluesOverviewVo> getAllClueByModelCode(String id, String modelCode);


}