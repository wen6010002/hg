package cn.szhg.infrastructure.clickhouse.mapper;




import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailGoodsVo;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.entity.HeadManifestExamEntity;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface CheckFacadeMapper extends BaseMapper<HeadManifestExamEntity> {

    Integer selectPersonName();

    List<CheckDetailResponseVo> selectGoodsFollowDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    List<CheckDetailResponseVo> selectHitNotCheckDetail(@Param("recordNo") String recordNo);


    List<CheckDetailResponseVo> selectCheckFocusDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    List<CheckDetailResponseVo> selectCheckFocusDetail5316(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);

    List<CheckDetailResponseVo> selectModifyDistributionFocusDetail(@Param("dto") CheckDetailRequestDto checkDetailRequestDto);
}
