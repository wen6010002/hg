package cn.szhg.oa.facade;

import cn.szhg.api.oa.request.DfljTablePageQueryRequest;
import cn.szhg.api.oa.response.data.DfljTableInfo;
import cn.szhg.api.oa.service.OaFacadeService;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;
import cn.szhg.oa.domain.entity.DfljTable;
import cn.szhg.oa.domain.entity.convertor.DfljTableConvertor;
import cn.szhg.oa.service.DfljTableService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * OA模块远程调用服务实现
 * @author system
 * @since 2025-08-20
 */
@DubboService(version = "1.0.0")
public class OaFacadeServiceImpl implements OaFacadeService {


}
