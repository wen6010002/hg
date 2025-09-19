package cn.szhg.api.customsbusiness.domain.entity.convertor;

import cn.szhg.api.customsbusiness.domain.entity.CrossFocusDetail;
import cn.szhg.api.customsbusiness.domain.entity.CrossPrescriptionDetail;
import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * Description
 *
 * @author 30597
 * @since 2025-04-14 14:48
 */
@Mapper(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface CrossDetailConvertor {
    CrossDetailConvertor INSTANCE = Mappers.getMapper(CrossDetailConvertor.class);

    CrossPrescriptionDetailResponseVo mapCheckDetailToVo(CrossPrescriptionDetail crossPrescriptionDetail);

    CrossFocusDetailResponseVo mapCheckFocusDetailToVo(CrossFocusDetail crossFocusDetail);



    /**
     * 转换为VO
     *
     * @param request
     * @return
     */
     List<CrossPrescriptionDetailResponseVo> mapCheckDetailToVo(List<CrossPrescriptionDetail> request);

    List<CrossFocusDetailResponseVo> mapCheckFocusDetailToVo(List<CrossFocusDetail> request);




}
