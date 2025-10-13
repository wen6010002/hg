package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.politics.ExportControlCheckRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.politics.ExportControlCheckEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ExportControlCheckMapper;
import cn.szhg.smartbrain.modeling.service.ExportControlCheckService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.ExportControlCheckVo;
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
public class ExportControlCheckServiceImpl implements ExportControlCheckService {

    private final ExportControlCheckMapper exportControlCheckMapper;
    private final CheckFacadeService checkFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;


    @Override
    public Page<ExportControlCheckVo> queryExportControlCheck(Page<ExportControlCheckRequestDto> page, ExportControlCheckRequestDto exportControlCheckRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(exportControlCheckRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return exportControlCheckMapper.queryExportControlCheckOther(page,exportControlCheckRequestDto,activeList,customsCodeList);
        }else {
            return exportControlCheckMapper.queryExportControlCheck(page, exportControlCheckRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getExportControlCheckTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(exportControlCheckMapper.selectCount(
                    new LambdaQueryWrapper<ExportControlCheckEntity>()
                            .eq(ExportControlCheckEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(exportControlCheckMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(exportControlCheckMapper.selectCount(null));

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createExportCheckEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        ExportControlCheckEntity exportControlCheckEntity = exportControlCheckMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(exportControlCheckEntity.getCustomsCode(),exportControlCheckEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setIEFlag(exportControlCheckEntity.getIEFlag());
        allCluesEntityNew.setEntityName(exportControlCheckEntity.getEntryId());
        allCluesEntityNew.setEntityType(ParamsType.CUSTOMS_DECLARATION_NUMBER.getCode());
        allCluesEntityNew.setStartTime(exportControlCheckEntity.getDDate());

        return allCluesEntityNew;
    }

    @Override
    public CheckDetailResponseVo queryExportControlCheckDetail(CheckDetailRequestDto checkDetailRequestDto) {
        HeadManifestExam headManifestExams = checkFacadeService.selectPoliticsCheckFocusDetail(checkDetailRequestDto).getData();
        return CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);
    }
}
