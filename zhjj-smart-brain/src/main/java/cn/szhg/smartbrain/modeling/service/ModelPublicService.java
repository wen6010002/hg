package cn.szhg.smartbrain.modeling.service;

import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckSplashedRequestDto;
import cn.szhg.api.customsbusiness.vo.check.*;
import cn.szhg.smartbrain.modeling.dto.HandlingCluesRequestDto;
import cn.szhg.smartbrain.modeling.dto.OperateRecordRequestDto;
import cn.szhg.smartbrain.modeling.entity.ModelVersionEntity;
import cn.szhg.smartbrain.modeling.vo.ModelProcessVo;
import cn.szhg.smartbrain.modeling.vo.ModelReferenceVo;
import cn.szhg.smartbrain.modeling.vo.OperateRecordVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

public interface ModelPublicService {
    /**
     *
     * @param operateRecordRequestDto
     * @return
     */
    List<OperateRecordVo> getHistoryResult(OperateRecordRequestDto operateRecordRequestDto);

    /**
     *
     * @param handlingCluesRequestDto
     * @return
     */
    Boolean HandlingClues(HandlingCluesRequestDto handlingCluesRequestDto);

    /**
     *
     * @param modelCode
     * @return
     */
    List<ModelVersionEntity> getModelVersion(String modelCode);

    /**
     *
     * @param modelCode
     * @return
     */
    List<ModelProcessVo> getModelProcess(String modelCode);

    /**
     *
     * @param modelCode
     * @return
     */
    List<ModelReferenceVo> getModelReference(String modelCode);

    /**
     *
     * @param operateRecordRequestDto
     * @return
     */
    Boolean withdrawClue(OperateRecordRequestDto operateRecordRequestDto);

    /**
     *
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailWorkFlowVo> queryWorkflowDetail(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto);

    /**
     *
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailGoodsVo> queryGoodsDetail(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto);

    /**
     *
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailLabVo> queryLabDetail(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto);

    /**
     *
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailEntryWorkFlowVo> queryEntryWorkflowDetail(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto);

    /**
     *
     * @param checkRequestDto
     * @return
     */
    List<CheckDetailResponseVo> getDeclarationHead(CheckSplashedRequestDto checkRequestDto);

    /**
     *
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailResponseVo> getDeclarationBody(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     *
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckSplashedFlowVo> getWorkFlow(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     *
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailResponseVo> getDeclarationInstr(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     *
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailResponseVo> getDeclarationExam(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     *
     * @param checkDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> getChangPending(CheckSplashedRequestDto checkDetailRequestDto);

    List<String> getActiveListByCode(Integer activeCode);
}
