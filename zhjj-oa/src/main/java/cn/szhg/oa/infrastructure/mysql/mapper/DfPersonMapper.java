package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.oa.domain.entity.dflj.DfPerson;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 子表 Mapper 接口
 *
 * @author jin
 */
@Mapper
public interface DfPersonMapper extends BaseMapper<DfPerson> {
}