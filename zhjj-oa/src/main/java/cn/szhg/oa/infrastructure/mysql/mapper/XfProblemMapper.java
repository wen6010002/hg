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


}
