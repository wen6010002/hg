package cn.szhg.infrastructure.clickhouse.mapper;



import cn.szhg.api.entity.CheckDetailGoodsVo;
import cn.szhg.api.entity.CheckDetailRequestDto;
import cn.szhg.entity.HeadManifestExamEntity;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface CheckFacadeMapper extends BaseMapper<HeadManifestExamEntity> {

    Integer selectPersonName();


    List<CheckDetailGoodsVo> selectGoodsFollowDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);
}
