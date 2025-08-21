package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.oa.domain.entity.dflj.DfljTablePerson;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 档案流转人员信息表 Mapper 接口
 * @author zhjj
 */
@Mapper
public interface DfljTablePersonMapper extends BaseMapper<DfljTablePerson> {

}