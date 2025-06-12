package cn.szhg.infrastructure.clickhouse.mapper;


import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossGoodsDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface CrossFacadeMapper {

    List<CrossFocusDetailResponseVo> selectCrossFocusDetail(@Param("dto") CrossDetailRequestDto crossDetailRequestDto);

    List<CrossPrescriptionDetailResponseVo> selectCrossPrescriptionDetail(@Param("dto") CrossDetailRequestDto crossDetailRequestDto);

    Page<CrossPrescriptionDetailResponseVo> selectCrossPrescriptionDetailPage(Page<CrossDetailRequestDto> page, @Param("dto") CrossDetailRequestDto crossDetailRequestDto);

    Page<CrossGoodsDetailResponseVo> selectCrossGoodsDetail(Page<CrossDetailRequestDto> page,@Param("invtNO") String invtNO);
}
