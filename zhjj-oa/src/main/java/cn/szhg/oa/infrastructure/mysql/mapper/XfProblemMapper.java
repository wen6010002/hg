package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.oa.domain.entity.XfProblem;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 信访问题表Mapper接口
 * @author system
 * @since 2025-08-20
 */
@Mapper
public interface XfProblemMapper extends BaseMapper<XfProblem> {

    /**
     * 根据关号和问题类型统计数量
     *
     * @param customsCode 关号（attribute02字段）
     * @param problemType 问题类型
     * @return 统计数量
     */
    Integer countByCustomsCodeAndType(@Param("customsCode") String customsCode, @Param("problemType") String problemType);

    /**
     * 根据关号获取所有相关问题
     *
     * @param customsCode 关号（attribute02字段）
     * @return 问题列表
     */
    List<XfProblem> selectByCustomsCode(@Param("customsCode") String customsCode);

    /**
     * 根据关号和问题类型查询问题列表
     *
     * @param customsCode 关号（attribute02字段）
     * @param problemType 问题类型
     * @return 问题列表
     */
    List<XfProblem> selectByCustomsCodeAndType(@Param("customsCode") String customsCode, @Param("problemType") String problemType);

    /**
     * 根据被反映人姓名查询问题列表
     *
     * @param personName 被反映人姓名（attribute01字段）
     * @return 问题列表
     */
    List<XfProblem> selectByPersonName(@Param("personName") String personName);

    /**
     * 根据问题类型查询问题列表
     *
     * @param problemType 问题类型
     * @return 问题列表
     */
    List<XfProblem> selectByProblemType(@Param("problemType") String problemType);
}