package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.travel.TravelDrivewayRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.TravelDrivewayMapper;
import cn.szhg.smartbrain.modeling.service.TravelDrivewayService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.TravelDrivewayVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class TravelDrivewayServiceImpl implements TravelDrivewayService {

    @Autowired
    private TravelDrivewayMapper TravelDrivewayMapper;
    @Override
    public Page<TravelDrivewayVo> queryTravelDriveway(Page<TravelDrivewayRequestDto> page, TravelDrivewayRequestDto TravelDrivewayRequestDto) {
        if (TravelDrivewayRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return TravelDrivewayMapper.queryTravelDrivewayOther(page,TravelDrivewayRequestDto,activeList);
        } else if (TravelDrivewayRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return TravelDrivewayMapper.queryTravelDrivewayOther(page,TravelDrivewayRequestDto,activeList);
        }else {
            return TravelDrivewayMapper.queryTravelDriveway(page, TravelDrivewayRequestDto);
        }
    }

    @Override
    public DataTopVo getTravelDrivewayTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(TravelDrivewayMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(TravelDrivewayMapper.selectCarsNum());
            dataTopVoNew.setPersonNum(TravelDrivewayMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
