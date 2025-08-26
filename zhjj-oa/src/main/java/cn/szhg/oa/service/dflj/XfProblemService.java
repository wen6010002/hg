package cn.szhg.oa.service.dflj;

import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.oa.domain.entity.dflj.XfProblem;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 信访问题表服务接口
 * @author system
 * @since 2025-08-20
 */
public interface XfProblemService extends IService<XfProblem> {

    /**
     * 获取线索信息
     *
     * @param code 关号
     * @return 线索信息
     */
    List<DeptInfo> getClueInfo(String code);


}
