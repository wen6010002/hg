package cn.szhg.oa.domain.service.dflj;

import cn.szhg.api.admin.response.data.Integrity;
import cn.szhg.api.oa.response.data.XfProblemInfo;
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
     * 统计问题线索摘要数量、党纪处分数量、党纪处分数量
     *
     * @param code 关号
     */
    Integrity countAllDisciplines(String code);

    /**
     * 获取列表
     */
    List<XfProblemInfo> getList(String code);
}
