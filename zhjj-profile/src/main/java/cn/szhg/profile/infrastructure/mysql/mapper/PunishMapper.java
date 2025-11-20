package cn.szhg.profile.infrastructure.mysql.mapper;

import cn.szhg.profile.domain.entity.personal.Punish;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author jin
* 针对表【punish】的数据库操作Mapper
*/
@Mapper
public interface PunishMapper extends BaseMapper<Punish> {
}