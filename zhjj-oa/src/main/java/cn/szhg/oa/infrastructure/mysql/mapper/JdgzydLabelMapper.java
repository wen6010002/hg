package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.oa.domain.entity.jdgz.JdgzydLabel;
import cn.szhg.oa.domain.entity.jdgz.request.JdgzydPageRequest;
import cn.szhg.oa.domain.vo.jdgz.JdgzydVO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 监督工作-监督工作要点表 Mapper接口
 */
@Mapper
public interface JdgzydLabelMapper extends BaseMapper<JdgzydLabel> {

    /**
     * 分页查询一级标签及二级标签信息
     * @param page 分页信息
     * @param request 查询条件
     * @param statusList 状态
     * @param userId 创建人id
     * @param mainIds 主表id
     * @return 查询结果
     */
    Page<JdgzydVO> pageQueryWithSecondLabel(Page<JdgzydVO> page,
                             @Param("request") JdgzydPageRequest request,
                             @Param("statusList") List<String> statusList,
                             @Param("userId") String userId,
                             @Param("mainIds") List<String> mainIds);

    /**
     * 根据id查询一级标签及二级标签信息
     * @param id 主表id
     * @return 查询结果
     */
    JdgzydVO queryByIdWithSecondLabel(@Param("id") String id);
}
