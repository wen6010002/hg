package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.oa.domain.entity.jdgz.SuperviseWorkLog;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 监督工作日志表 Mapper接口
 */
@Mapper
public interface SuperviseWorkLogMapper extends BaseMapper<SuperviseWorkLog> {
}
