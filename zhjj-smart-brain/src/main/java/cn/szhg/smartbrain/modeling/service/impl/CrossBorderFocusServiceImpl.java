package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.cross.CrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CrossBorderFocusMapper;
import cn.szhg.smartbrain.modeling.service.CrossBorderFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossBorderFocusVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class CrossBorderFocusServiceImpl implements CrossBorderFocusService {

    @Autowired
    private CrossBorderFocusMapper CrossBorderFocusMapper;

    @Override
    public Page<CrossBorderFocusVo> queryCrossBorderFocus(Page<CrossBorderFocusRequestDto> page, CrossBorderFocusRequestDto CrossBorderFocusRequestDto) {
        if (CrossBorderFocusRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return CrossBorderFocusMapper.selectCrossBorderFocusOther(page,CrossBorderFocusRequestDto,activeList);
        } else if (CrossBorderFocusRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return CrossBorderFocusMapper.selectCrossBorderFocusOther(page,CrossBorderFocusRequestDto,activeList);
        }else {
            return CrossBorderFocusMapper.selectCrossBorderFocus(page,CrossBorderFocusRequestDto);
        }
    }

    @Override
    public DataTopVo getCrossBorderFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(CrossBorderFocusMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(CrossBorderFocusMapper.selectCustomsNum());

            // TODO: 2025/4/22 需要ck查询
//            dataTopVoNew.setPersonNum(hitNotCheckMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

}
