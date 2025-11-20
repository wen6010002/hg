package cn.szhg.facade;


import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.dto.animalPlant.AnimalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.service.AnimalPlantFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.infrastructure.clickhouse.mapper.AnimalPlantFacadeMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
@DubboService(version="1.0.0")
public class AnimalPlantFacadeServiceImpl implements AnimalPlantFacadeService {


    private final AnimalPlantFacadeMapper animalPlantFacadeMapper;
    @Override
    public MultiResponse<CheckDetailResponseVo> selectSamplingInspectionDetail(AnimalPlantDetailRequestDto requestDto) {
        return MultiResponse.of(animalPlantFacadeMapper.selectSamplingInspectionDetail(requestDto));
    }

    @Override
    public MultiResponse<CheckDetailResponseVo> selectPrescriptionInspectionDetail(AnimalPlantDetailRequestDto requestDto) {
        return MultiResponse.of(animalPlantFacadeMapper.selectPrescriptionInspectionDetail(requestDto));
    }

    @Override
    public MultiResponse<HeadManifestExam> selectConcentrationInspectionDetail(AnimalPlantDetailRequestDto requestDto) {
        String flag=requestDto.getFlag();
        if(flag.equals("I")){
            return MultiResponse.of(animalPlantFacadeMapper.selectConcentrationInspectionDetail1(requestDto));

        }
        else{
            return MultiResponse.of(animalPlantFacadeMapper.selectConcentrationInspectionDetail2(requestDto));
        }
    }

    @Override
    public MultiResponse<CheckDetailResponseVo> selectConsistencyInspectionDetail(AnimalPlantDetailRequestDto requestDto) {
        return MultiResponse.of(animalPlantFacadeMapper.selectConsistencyInspectionDetail(requestDto));
    }

    @Override
    public MultiResponse<HeadManifestExam> selectFreightInspection(AnimalPlantDetailRequestDto requestDto) {
        if(requestDto.getFlag().equals("I")){
            return MultiResponse.of(animalPlantFacadeMapper.selectFreightInspection1(requestDto));
        }
        else{
            return MultiResponse.of(animalPlantFacadeMapper.selectFreightInspection2(requestDto));
        }
    }
}
