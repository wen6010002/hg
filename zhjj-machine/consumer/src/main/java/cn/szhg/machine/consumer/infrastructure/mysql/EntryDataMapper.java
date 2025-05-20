package cn.szhg.machine.consumer.infrastructure.mysql;

import cn.szhg.machine.consumer.domain.entity.EntryData;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * Description
 *
 * @author 30597
 * @since 2025-05-20 13:02
 */
@Mapper
public interface EntryDataMapper extends BaseMapper<EntryData> {
}
