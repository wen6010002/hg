package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.travel.DrivewayFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.DrivewayFocusMapper;
import cn.szhg.smartbrain.modeling.service.DrivewayFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.DrivewayFocusVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class DrivewayFocusServiceImpl implements DrivewayFocusService {

    @Autowired
    private DrivewayFocusMapper DrivewayFocusMapper;

    @Override
    public Page<DrivewayFocusVo> queryDrivewayFocus(Page<DrivewayFocusRequestDto> page, DrivewayFocusRequestDto DrivewayFocusRequestDto) {
        if (DrivewayFocusRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return DrivewayFocusMapper.selectDrivewayFocusOther(page,DrivewayFocusRequestDto,activeList);
        } else if (DrivewayFocusRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return DrivewayFocusMapper.selectDrivewayFocusOther(page,DrivewayFocusRequestDto,activeList);
        }else {
            return DrivewayFocusMapper.selectDrivewayFocus(page,DrivewayFocusRequestDto);
        }
    }

    @Override
    public DataTopVo getDrivewayFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(DrivewayFocusMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(DrivewayFocusMapper.selectCarsNum());
            dataTopVoNew.setPersonNum(DrivewayFocusMapper.selectPersonNum());


            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

}
