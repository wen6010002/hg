package cn.szhg.schedule.grant.infrastructure.mysql.mapper;

import cn.szhg.schedule.grant.domain.entity.ModelInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

public interface ModelInfoMapper  extends BaseMapper<ModelInfo> {


    List<ModelInfo> selectListMyself();


}
