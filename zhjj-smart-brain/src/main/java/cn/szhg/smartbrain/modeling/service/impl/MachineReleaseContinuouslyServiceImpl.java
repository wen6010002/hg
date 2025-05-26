package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.image.MachineReleaseContinuouslyRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.MachineReleaseContinuouslyMapper;
import cn.szhg.smartbrain.modeling.service.MachineReleaseContinuouslyService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class MachineReleaseContinuouslyServiceImpl implements MachineReleaseContinuouslyService {

    @Autowired
    private MachineReleaseContinuouslyMapper MachineReleaseContinuouslyMapper;

    @Override
    public Page<MachineReleaseContinuouslyVo> queryMachineReleaseContinuously(Page<MachineReleaseContinuouslyRequestDto> page, MachineReleaseContinuouslyRequestDto MachineReleaseContinuouslyRequestDto) {
        if (MachineReleaseContinuouslyRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return MachineReleaseContinuouslyMapper.selectMachineReleaseContinuouslyOther(page,MachineReleaseContinuouslyRequestDto,activeList);
        } else if (MachineReleaseContinuouslyRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return MachineReleaseContinuouslyMapper.selectMachineReleaseContinuouslyOther(page,MachineReleaseContinuouslyRequestDto,activeList);
        }else {
            return MachineReleaseContinuouslyMapper.selectMachineReleaseContinuously(page,MachineReleaseContinuouslyRequestDto);
        }
    }

    @Override
    public DataTopVo getMachineReleaseContinuouslyTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(MachineReleaseContinuouslyMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(MachineReleaseContinuouslyMapper.selectCustomsNum());

            // TODO: 2025/4/22 需要ck查询
//            dataTopVoNew.setPersonNum(hitNotCheckMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

}
