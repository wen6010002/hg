package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.LicenceSupervisionDataVo;
import cn.szhg.smartbrain.modeling.dto.politics.LicenceSupervisionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.politics.LicenceSupervisionEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.LicenceSupervisionMapper;
import cn.szhg.smartbrain.modeling.service.LicenceSupervisionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.LicenceSupervisionVo;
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
public class LicenceSupervisionServiceImpl implements LicenceSupervisionService {

    private final LicenceSupervisionMapper LicenceSupervisionMapper;
    private final CheckFacadeService checkFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;



    @Override
    public Page<LicenceSupervisionVo> queryLicenceSupervision(Page<LicenceSupervisionRequestDto> page, LicenceSupervisionRequestDto LicenceSupervisionRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(LicenceSupervisionRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return LicenceSupervisionMapper.queryLicenceSupervisionOther(page,LicenceSupervisionRequestDto,activeList,customsCodeList);
        }else {
            return LicenceSupervisionMapper.queryLicenceSupervision(page, LicenceSupervisionRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getLicenceSupervisionTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(LicenceSupervisionMapper.selectCount(
                    new LambdaQueryWrapper<LicenceSupervisionEntity>()
                            .eq(LicenceSupervisionEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(LicenceSupervisionMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(LicenceSupervisionMapper.selectCount(null));

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createLicenceSupervisionEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        LicenceSupervisionEntity LicenceSupervisionEntity = LicenceSupervisionMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(LicenceSupervisionEntity.getCustomsCode(),LicenceSupervisionEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setIEFlag(LicenceSupervisionEntity.getIEFlag());
        allCluesEntityNew.setEntityName(LicenceSupervisionEntity.getEntryId());
        allCluesEntityNew.setEntityType(ParamsType.CUSTOMS_DECLARATION_NUMBER.getCode());
        allCluesEntityNew.setStartTime(LicenceSupervisionEntity.getIEDate());

        return allCluesEntityNew;
    }

    @Override
    public CheckDetailResponseVo queryLicenceSupervisionDetail(CheckDetailRequestDto checkDetailRequestDto) {
        HeadManifestExam headManifestExams = checkFacadeService.selectPoliticsCheckFocusDetail(checkDetailRequestDto).getData();
        return CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);
    }

    @Override
    public List<LicenceSupervisionDataVo> getLicenceSupervisionData(CheckDetailRequestDto checkDetailRequestDto) {
        return checkFacadeService.selectLicenceSupervisionData(checkDetailRequestDto).getDatas();
    }
}
