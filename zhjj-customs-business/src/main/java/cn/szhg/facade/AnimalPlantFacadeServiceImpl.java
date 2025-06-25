package cn.szhg.facade;


import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.service.AnimalPlantFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.infrastructure.clickhouse.mapper.AnimalPlantFacadeMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
@DubboService(version="1.0.0")
public class AnimalPlantFacadeServiceImpl implements AnimalPlantFacadeService {

    @Autowired
    private AnimalPlantFacadeMapper animalPlantFacadeMapper;
    @Override
    public List<CheckDetailResponseVo> selectSamplingInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return animalPlantFacadeMapper.selectSamplingInspectionDetail(animalPlantDetailRequestDto);
    }

    @Override
    public List<CheckDetailResponseVo> selectPrescriptionInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return animalPlantFacadeMapper.selectPrescriptionInspectionDetail(animalPlantDetailRequestDto);
    }

    @Override
    public List<CheckDetailResponseVo> selectConcentrationInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        String flag=animalPlantDetailRequestDto.getFlag();
        if(flag.equals("I")){
            return animalPlantFacadeMapper.selectConcentrationInspectionDetail1(animalPlantDetailRequestDto);
        }
        else{
            return animalPlantFacadeMapper.selectConcentrationInspectionDetail2(animalPlantDetailRequestDto);
        }
    }

    @Override
    public List<CheckDetailResponseVo> selectConsistencyInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        return animalPlantFacadeMapper.selectConsistencyInspectionDetail(animalPlantDetailRequestDto);
    }

    @Override
    public List<HeadManifestExam> selectFreightInspection(animalPlantDetailRequestDto animalPlantDetailRequestDto) {
        if(animalPlantDetailRequestDto.getFlag().equals("I") || animalPlantDetailRequestDto.getModelCode().equals("ConsistencyInspection")){
            return animalPlantFacadeMapper.selectFreightInspection1(animalPlantDetailRequestDto);
        }
        else{
            return animalPlantFacadeMapper.selectFreightInspection2(animalPlantDetailRequestDto);
        }
    }
}
