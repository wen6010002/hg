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

    /**
     * 删除档案流转记录（仅允许删除草稿状态的记录）
     * @param id 记录ID
     * @return 是否删除成功
     */
    boolean deleteById(Long id);
}
