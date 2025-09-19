package cn.szhg.infrastructure.clickhouse.mapper;


import cn.szhg.api.customsbusiness.domain.entity.CrossFocusDetail;
import cn.szhg.api.customsbusiness.domain.entity.CrossPrescriptionDetail;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.cross.CrossGoodsDetailResponseVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface CrossFacadeMapper {

    List<CrossFocusDetail> selectCrossFocusDetail(@Param("dto") CrossDetailRequestDto crossDetailRequestDto);



    Page<CrossPrescriptionDetail> selectCrossPrescriptionDetailPage(Page<CrossDetailRequestDto> page, @Param("dto") CrossDetailRequestDto crossDetailRequestDto);

    Page<CrossGoodsDetailResponseVo> selectCrossGoodsDetail(Page<CrossDetailRequestDto> page,@Param("invtNO") String invtNO);

    List<CrossPrescriptionDetail> selectCrossPrescriptionDetail(@Param("dto") CrossDetailRequestDto crossDetailRequestDto);
}
