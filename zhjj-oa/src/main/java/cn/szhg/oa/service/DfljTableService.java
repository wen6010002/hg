package cn.szhg.oa.service;

import cn.szhg.oa.domain.entity.request.DfljTablePageQueryRequest;
import cn.szhg.oa.domain.entity.DfljTable;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 档案流转表服务接口
 * @author system
 * @since 2025-08-20
 */
public interface DfljTableService extends IService<DfljTable> {


    IPage<DfljTable> queryPage(DfljTablePageQueryRequest request);
}
