package cn.szhg.api.customsbusiness.domain.entity.convertor;

import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.HitNotCheckInformation;
import cn.szhg.api.customsbusiness.domain.entity.PassengerIeUnique;
import cn.szhg.api.customsbusiness.domain.entity.PassengerVehicle;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.HitNotCheckInformationVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseLocalVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.search.SearchLaneDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchMachineDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchManDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchTrajectoryDetailVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelPassOutVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelResponseDetailVo;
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
public interface TravelDetailConvertor {
    TravelDetailConvertor INSTANCE = Mappers.getMapper(TravelDetailConvertor.class);

    TravelResponseDetailVo mapTravelDetailToVo(PassengerVehicle passengerVehicle);

    TravelPassOutVo mapTravelPassOutToVo(PassengerVehicle passengerVehicle);

    SearchTrajectoryDetailVo  mapCheckSearchTrajectoryDetailToVo(PassengerIeUnique headManifestExam);

    SearchLaneDetailVo  mapCheckSearchLaneDetailToVo(PassengerVehicle passengerVehicle);
    /**
     * 转换为VO
     *
     * @param request
     * @return
     */
    public List<TravelResponseDetailVo> mapTravelDetailToVo(List<PassengerVehicle> request);


    public List<TravelPassOutVo> mapTravelPassOutToVo(List<PassengerVehicle> request);
    public Page<SearchTrajectoryDetailVo> mapCheckSearchTrajectoryDetailToVo(Page<PassengerIeUnique> request);

    public Page<SearchLaneDetailVo> mapCheckSearchLaneDetailToVo(Page<PassengerVehicle> request);

}
