package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.CheckRecordAbnormalRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.CheckRecordAbnormalEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.CheckRecordAbnormalMapper;
import cn.szhg.smartbrain.modeling.service.CheckRecordAbnormalService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckRecordAbnormalVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;



@Service
@Slf4j
@RequiredArgsConstructor
public class CheckRecordAbnormalServiceImpl implements CheckRecordAbnormalService {

    private final CheckRecordAbnormalMapper CheckRecordAbnormalMapper;
    private final CheckFacadeService checkFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;



    @Override
    public Page<CheckRecordAbnormalVo> queryCheckRecordAbnormal(Page<CheckRecordAbnormalRequestDto> page, CheckRecordAbnormalRequestDto checkRecordAbnormalRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(checkRecordAbnormalRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return CheckRecordAbnormalMapper.queryCheckRecordAbnormalOther(page,checkRecordAbnormalRequestDto,activeList,customsCodeList);
        }else {
            return CheckRecordAbnormalMapper.queryCheckRecordAbnormal(page, checkRecordAbnormalRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getCheckRecordAbnormalTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(CheckRecordAbnormalMapper.selectCount(
                    new LambdaQueryWrapper<CheckRecordAbnormalEntity>()
                            .eq(CheckRecordAbnormalEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(CheckRecordAbnormalMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum(CheckRecordAbnormalMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createCheckRaEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        CheckRecordAbnormalEntity checkRecordAbnormalEntity = CheckRecordAbnormalMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(checkRecordAbnormalEntity.getCustomsCode(),checkRecordAbnormalEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setIEFlag(checkRecordAbnormalEntity.getIEFlag());
        allCluesEntityNew.setEntityName(checkRecordAbnormalEntity.getEntryId());
        allCluesEntityNew.setEntityType(ParamsType.CUSTOMS_DECLARATION_NUMBER.getCode());
        allCluesEntityNew.setAscription(checkRecordAbnormalEntity.getManChkPerson1()+" "+checkRecordAbnormalEntity.getManChkPerson2()+" "+checkRecordAbnormalEntity.getChief());
        allCluesEntityNew.setStartTime(checkRecordAbnormalEntity.getManChkTimeStart().toString());
        allCluesEntityNew.setEndTime(checkRecordAbnormalEntity.getManChkTimeEnd().toString());
        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryCheckRecordAbnormalDetail(CheckDetailRequestDto checkDetailRequestDto) {
        List<HeadManifestExam> headManifestExams = checkFacadeService.selectCheckRecordAbnormalDetail(checkDetailRequestDto).getDatas();
        return CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);
    }
}
