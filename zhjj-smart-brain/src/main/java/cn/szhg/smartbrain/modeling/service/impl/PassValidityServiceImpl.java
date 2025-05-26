package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.integrated.PassValidityRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.PassValidityMapper;
import cn.szhg.smartbrain.modeling.service.PassValidityService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.integrated.PassValidityVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class PassValidityServiceImpl implements PassValidityService {

    @Autowired
    private PassValidityMapper PassValidityMapper;

    @Override
    public Page<PassValidityVo> queryPassValidity(Page<PassValidityRequestDto> page, PassValidityRequestDto PassValidityRequestDto) {
        if (PassValidityRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return PassValidityMapper.selectPassValidityOther(page,PassValidityRequestDto,activeList);
        } else if (PassValidityRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return PassValidityMapper.selectPassValidityOther(page,PassValidityRequestDto,activeList);
        }else {
            return PassValidityMapper.selectPassValidity(page,PassValidityRequestDto);
        }
    }

    @Override
    public DataTopVo getPassValidityTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(PassValidityMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(PassValidityMapper.selectCustomsNum());

            // TODO: 2025/4/22 需要ck查询
//            dataTopVoNew.setPersonNum(hitNotCheckMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

}
