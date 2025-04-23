package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.check.FinalClearanceRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.FinalClearanceMapper;
import cn.szhg.smartbrain.modeling.service.FinalClearanceService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.FinalClearanceVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class FinalClearanceServiceImpl implements FinalClearanceService {

    @Autowired
    private FinalClearanceMapper FinalClearanceMapper;

    @Override
    public Page<FinalClearanceVo> queryFinalClearance(Page<FinalClearanceRequestDto> page, FinalClearanceRequestDto FinalClearanceRequestDto) {
        if (FinalClearanceRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return FinalClearanceMapper.queryFinalClearanceOther(page,FinalClearanceRequestDto,activeList);
        } else if (FinalClearanceRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return FinalClearanceMapper.queryFinalClearanceOther(page,FinalClearanceRequestDto,activeList);
        }else {
            return FinalClearanceMapper.queryFinalClearance(page, FinalClearanceRequestDto);
        }
    }

    @Override
    public DataTopVo getFinalClearanceTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(FinalClearanceMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(FinalClearanceMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(FinalClearanceMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
