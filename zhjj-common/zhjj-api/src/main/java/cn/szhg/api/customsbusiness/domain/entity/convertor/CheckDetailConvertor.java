package cn.szhg.api.customsbusiness.domain.entity.convertor;

import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.HitNotCheckInformation;
import cn.szhg.api.customsbusiness.domain.entity.PassengerIeUnique;
import cn.szhg.api.customsbusiness.domain.entity.PassengerVehicle;
import cn.szhg.api.customsbusiness.dto.search.SearchMachineDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.HitNotCheckInformationVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseLocalVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.search.SearchLaneDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchMachineDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchManDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchTrajectoryDetailVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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

    MailDetailResponseLocalVo mapHitDetailToVo(MailDetailResponseVo mailDetailResponseVo);

    SearchManDetailVo mapCheckSearchDetailToVo(HeadManifestExam headManifestExam);

    SearchMachineDetailVo mapCheckSearchMachineDetailToVo(HeadManifestExam headManifestExam);

    SearchTrajectoryDetailVo  mapCheckSearchTrajectoryDetailToVo(PassengerIeUnique headManifestExam);

    SearchLaneDetailVo  mapCheckSearchLaneDetailToVo(PassengerVehicle passengerVehicle);
    /**
     * 转换为VO
     *
     * @param request
     * @return
     */
    public List<CheckDetailResponseVo> mapCheckDetailToVo(List<HeadManifestExam> request);

    public List<MailDetailResponseLocalVo> mapMailCheckDetailToVo(List<MailDetailResponseVo> request);

    public Page<SearchManDetailVo> mapCheckSearchDetailToVo(Page<HeadManifestExam> request);

    public List<HitNotCheckInformationVo> mapHitDetailToVo(List<HitNotCheckInformation> request);

    public  Page<SearchMachineDetailVo> mapCheckSearchMachineDetailToVo(Page<HeadManifestExam> request);

    public Page<SearchTrajectoryDetailVo> mapCheckSearchTrajectoryDetailToVo(Page<PassengerIeUnique> request);

    public Page<SearchLaneDetailVo> mapCheckSearchLaneDetailToVo(Page<PassengerVehicle> request);

}
