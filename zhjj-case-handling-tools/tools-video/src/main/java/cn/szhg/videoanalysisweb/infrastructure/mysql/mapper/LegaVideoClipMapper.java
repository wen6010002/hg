package cn.szhg.videoanalysisweb.infrastructure.mysql.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface LegaVideoClipMapper extends BaseMapper<LegaVideoClipEntity> {
//    int deleteByIdInList(@Param("list") List<String> idList);

    List<LegaVideoClipEntity> getVideoClipList( @Param("entity")  LegaVideoClipEntity videoClip);
}
