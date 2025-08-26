package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.api.admin.response.data.Integrity;
import cn.szhg.oa.domain.entity.dflj.XfProblem;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 信访问题表Mapper接口
 * @author system
 * @since 2025-08-20
 */
@Mapper
public interface XfProblemMapper extends BaseMapper<XfProblem> {
    /**
     * 干部廉政档案-问题线索摘要数量、党纪处分数量、党纪处分数量
     * 查同一张表xf_problem
     *
     * @param code 关号
     */
    Integrity countAllDisciplines(String code);
}
