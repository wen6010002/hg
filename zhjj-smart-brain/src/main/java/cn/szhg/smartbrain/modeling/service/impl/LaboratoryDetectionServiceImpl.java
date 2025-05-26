package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.politics.LaboratoryDetectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.LaboratoryDetectionMapper;
import cn.szhg.smartbrain.modeling.service.LaboratoryDetectionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.LaboratoryDetectionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class LaboratoryDetectionServiceImpl implements LaboratoryDetectionService {

    @Autowired
    private LaboratoryDetectionMapper LaboratoryDetectionMapper;

    @Override
    public Page<LaboratoryDetectionVo> queryLaboratoryDetection(Page<LaboratoryDetectionRequestDto> page, LaboratoryDetectionRequestDto LaboratoryDetectionRequestDto) {
        if (LaboratoryDetectionRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return LaboratoryDetectionMapper.queryLaboratoryDetectionOther(page,LaboratoryDetectionRequestDto,activeList);
        } else if (LaboratoryDetectionRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return LaboratoryDetectionMapper.queryLaboratoryDetectionOther(page,LaboratoryDetectionRequestDto,activeList);
        }else {
            return LaboratoryDetectionMapper.queryLaboratoryDetection(page, LaboratoryDetectionRequestDto);
        }
    }

    @Override
    public DataTopVo getLaboratoryDetectionTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(LaboratoryDetectionMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(LaboratoryDetectionMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(LaboratoryDetectionMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
