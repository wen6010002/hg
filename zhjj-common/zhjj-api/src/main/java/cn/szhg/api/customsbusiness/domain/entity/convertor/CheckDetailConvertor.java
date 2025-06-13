package cn.szhg.api.customsbusiness.domain.entity.convertor;

import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.HitNotCheckInformation;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.HitNotCheckInformationVo;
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
public interface CheckDetailConvertor {
    CheckDetailConvertor INSTANCE = Mappers.getMapper(CheckDetailConvertor.class);

    CheckDetailResponseVo mapCheckDetailToVo(HeadManifestExam headManifestExam);

    HitNotCheckInformationVo mapHitDetailToVo(HitNotCheckInformation hitNotCheckInformation);

    /**
     * 转换为VO
     *
     * @param request
     * @return
     */
    public List<CheckDetailResponseVo> mapCheckDetailToVo(List<HeadManifestExam> request);
    public List<HitNotCheckInformationVo> mapHitDetailToVo(List<HitNotCheckInformation> request);

}
