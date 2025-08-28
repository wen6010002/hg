package cn.szhg.admin.infrastructure.mysql.mapper;

import cn.szhg.admin.domain.entity.ModelInfo;
import cn.szhg.api.admin.response.data.ModelInfoWithMenuId;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ModelInfoMapper extends BaseMapper<ModelInfo> {

    List<ModelInfoWithMenuId> selectModelInfoWithMenuId();
}
