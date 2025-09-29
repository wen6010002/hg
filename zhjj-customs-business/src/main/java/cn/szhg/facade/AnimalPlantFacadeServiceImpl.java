package cn.szhg.facade;


import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.dto.animalPlant.AnimalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.service.AnimalPlantFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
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
    public List<CheckDetailResponseVo> selectSamplingInspectionDetail(AnimalPlantDetailRequestDto requestDto) {
        return animalPlantFacadeMapper.selectSamplingInspectionDetail(requestDto);
    }

    @Override
    public List<CheckDetailResponseVo> selectPrescriptionInspectionDetail(AnimalPlantDetailRequestDto requestDto) {
        return animalPlantFacadeMapper.selectPrescriptionInspectionDetail(requestDto);
    }

    @Override
    public List<HeadManifestExam> selectConcentrationInspectionDetail(AnimalPlantDetailRequestDto requestDto) {
        String flag=requestDto.getFlag();
        if(flag.equals("I")){
            return animalPlantFacadeMapper.selectConcentrationInspectionDetail1(requestDto);
        }
        else{
            return animalPlantFacadeMapper.selectConcentrationInspectionDetail2(requestDto);
        }
    }

    @Override
    public List<CheckDetailResponseVo> selectConsistencyInspectionDetail(AnimalPlantDetailRequestDto requestDto) {
        return animalPlantFacadeMapper.selectConsistencyInspectionDetail(requestDto);
    }

    @Override
    public List<HeadManifestExam> selectFreightInspection(AnimalPlantDetailRequestDto requestDto) {
        if(requestDto.getFlag().equals("I")){
            return animalPlantFacadeMapper.selectFreightInspection1(requestDto);
        }
        else{
            return animalPlantFacadeMapper.selectFreightInspection2(requestDto);
        }
    }
}
