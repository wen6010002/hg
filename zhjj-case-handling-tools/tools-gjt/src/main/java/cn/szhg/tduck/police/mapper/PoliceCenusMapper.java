package cn.szhg.tduck.police.mapper;

import cn.szhg.tduck.police.entity.PeopleCensusEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


public interface PoliceCenusMapper extends BaseMapper<PeopleCensusEntity> {

    List<PeopleCensusEntity> selectByFileId(String fileId);
}
