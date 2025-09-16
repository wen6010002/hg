package cn.szhg.admin.facade;

import cn.szhg.admin.domain.service.ModelInfoService;
import cn.szhg.api.admin.response.data.ModelInfoWithMenuId;
import cn.szhg.api.admin.service.ModelInfoFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;

import java.util.List;

@RequiredArgsConstructor
@DubboService(version = "1.0.0")
public class ModelInfoFacadeImpl implements ModelInfoFacadeService {

    private final ModelInfoService modelInfoService;
    @Override
    public MultiResponse<ModelInfoWithMenuId> selectModelInfoWithMenuId() {
        List<ModelInfoWithMenuId> modelInfoWithMenuIds = modelInfoService.selectModelInfoWithMenuId();
        return MultiResponse.of(modelInfoWithMenuIds);
    }

    @Override
    public MultiResponse<String> getModelTableNameList() {
        return MultiResponse.of(modelInfoService.getModelTableNameList());
    }
}
