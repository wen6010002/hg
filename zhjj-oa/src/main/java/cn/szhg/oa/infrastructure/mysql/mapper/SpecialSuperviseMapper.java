package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.oa.domain.entity.jdgz.SpecialSupervice;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 专项监督表mapper层
 */
@Mapper
public interface SpecialSuperviseMapper extends BaseMapper<SpecialSupervice> {
}
