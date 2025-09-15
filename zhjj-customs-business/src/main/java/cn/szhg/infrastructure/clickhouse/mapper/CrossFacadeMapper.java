package cn.szhg.infrastructure.clickhouse.mapper;


import cn.szhg.api.customsbusiness.domain.entity.CrossPrescriptionDetail;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossGoodsDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import cn.szhg.base.response.PageResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface CrossFacadeMapper {

    List<CrossFocusDetailResponseVo> selectCrossFocusDetail(@Param("dto") CrossDetailRequestDto crossDetailRequestDto);



    PageResponse<CrossPrescriptionDetailResponseVo> selectCrossPrescriptionDetailPage(PageResponse<CrossDetailRequestDto> PageResponse, @Param("dto") CrossDetailRequestDto crossDetailRequestDto);

    PageResponse<CrossGoodsDetailResponseVo> selectCrossGoodsDetail(PageResponse<CrossDetailRequestDto> PageResponse,@Param("invtNO") String invtNO);

    List<CrossPrescriptionDetail> selectCrossPrescriptionDetail(@Param("dto") CrossDetailRequestDto crossDetailRequestDto);
}
