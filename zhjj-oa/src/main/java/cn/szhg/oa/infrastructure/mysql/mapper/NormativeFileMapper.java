package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.oa.domain.entity.jdgz.NormativeFile;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 规范性文件数据访问层接口
 * 提供对规范性文件表的数据库操作，包括增删改查等基本功能
 */
@Mapper
public interface NormativeFileMapper extends BaseMapper<NormativeFile> {
}
