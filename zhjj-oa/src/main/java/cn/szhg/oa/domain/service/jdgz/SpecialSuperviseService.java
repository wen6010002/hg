package cn.szhg.oa.domain.service.jdgz;

import cn.szhg.oa.domain.entity.jdgz.SpecialSupervice;
import cn.szhg.oa.domain.entity.jdgz.request.ZxjdPageRequest;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

public interface SpecialSuperviseService extends IService<SpecialSupervice> {

    /**
     * 专项监督立项页分页查询
     * @param request 请求条件
     * @return 分页结果
     */
    Page<SpecialSupervice> pageQueryCreate(ZxjdPageRequest request);
}
