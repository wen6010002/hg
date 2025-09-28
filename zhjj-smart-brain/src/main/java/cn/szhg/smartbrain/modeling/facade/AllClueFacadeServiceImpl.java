package cn.szhg.smartbrain.modeling.facade;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.smartbrain.request.TraceRequest;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.AbnormalCluesVo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;
import cn.szhg.smartbrain.modeling.service.AllClueService;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;

/**
 * 线索模块门面实现
 */
@DubboService(version = "1.0.0")
@RequiredArgsConstructor
public class AllClueFacadeServiceImpl implements AllClueFacadeService {

    private final AllClueService allClueService;

    @Override
    public SingleResponse<Integer> getAbnormalClueSumByTableName(String tableName, String customCode, TimeCondition timeCondition) {
        return SingleResponse.of(allClueService.getAbnormalClueSumByTableName(tableName, customCode, timeCondition));
    }

    @Override
    public SingleResponse<Integer> getCountClueByStatus(String customCode, String status, TimeCondition timeCondition) {
        return SingleResponse.of(allClueService.getCountClueByStatus(customCode, status, timeCondition));
    }

    @Override
    public MultiResponse<AllClueInfo> getCustomClueList(TraceRequest request) {
        return MultiResponse.of(allClueService.getCustomClueList(request));
    }

    @Override
    public SingleResponse<AbnormalCluesVo> getAbnormalClueSumByCustoms(String customCode) {
        return SingleResponse.of(allClueService.getAbnormalClueSumByCustoms(customCode));
    }

}