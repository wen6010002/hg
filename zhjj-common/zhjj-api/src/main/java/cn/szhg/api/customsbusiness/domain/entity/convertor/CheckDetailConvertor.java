package cn.szhg.api.customsbusiness.domain.entity.convertor;

import cn.szhg.api.customsbusiness.domain.entity.*;
import cn.szhg.api.customsbusiness.vo.check.*;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseLocalVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.search.SearchMachineDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchManDetailVo;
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

    CheckDetailWorkFlowVo mapCheckWorkFlowToVo(CheckDetailWorkFlow checkDetailWorkFlow);

    HitNotCheckInformationVo mapHitDetailToVo(HitNotCheckInformation hitNotCheckInformation);

    MailDetailResponseLocalVo mapHitDetailToVo(MailDetailResponseVo mailDetailResponseVo);

    SearchManDetailVo mapCheckSearchDetailToVo(HeadManifestExam headManifestExam);

    SearchMachineDetailVo mapCheckSearchMachineDetailToVo(HeadManifestExam headManifestExam);

    /**
     * 转换为VO
     *
     * @param request
     * @return
     */
     List<CheckDetailResponseVo> mapCheckDetailToVo(List<HeadManifestExam> request);

     List<CheckDetailWorkFlowVo> mapCheckWorkFlowToVo(List<CheckDetailWorkFlow> request);

    List<CheckDetailEntryWorkFlowVo> mapCheckDetailEntryWorkToVo(List<CheckDetailEntryWorkFlow> request);

    List<CheckDetailLabVo> mapCheckDetailLabToVo(List<CheckDetailLab> request);


     List<MailDetailResponseLocalVo> mapMailCheckDetailToVo(List<MailDetailResponseVo> request);

     List<SearchManDetailVo> mapCheckSearchDetailToVo(List<HeadManifestExam> request);

     List<HitNotCheckInformationVo> mapHitDetailToVo(List<HitNotCheckInformation> request);

      List<SearchMachineDetailVo> mapCheckSearchMachineDetailToVo(List<HeadManifestExam> request);

}
