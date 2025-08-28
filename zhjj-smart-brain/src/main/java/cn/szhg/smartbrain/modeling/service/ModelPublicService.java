package cn.szhg.smartbrain.modeling.service;

import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckSplashedRequestDto;
import cn.szhg.api.customsbusiness.vo.check.*;
import cn.szhg.base.response.PageResponse;
import cn.szhg.smartbrain.modeling.dto.HandlingCluesRequestDto;
import cn.szhg.smartbrain.modeling.dto.OperateRecordRequestDto;
import cn.szhg.smartbrain.modeling.entity.ModelVersionEntity;
import cn.szhg.smartbrain.modeling.vo.ModelProcessVo;
import cn.szhg.smartbrain.modeling.vo.ModelReferenceVo;
import cn.szhg.smartbrain.modeling.vo.OperateRecordVo;

import java.util.List;

public interface ModelPublicService {
    /**
     *线索处理查看历史记录
     * @param operateRecordRequestDto 线索处理入参
     * @return  线索处理回参
     */
    List<OperateRecordVo> getHistoryResult(OperateRecordRequestDto operateRecordRequestDto);

    /**
     *线索处理
     * 0  已处理
     * 1  未处理
     * 2  了结
     * 3  转核实
     * 4  重点关注
     * 5  暂存
     * @param handlingCluesRequestDto 线索处理入参
     * @return 是否处理
     */
    Boolean HandlingClues(HandlingCluesRequestDto handlingCluesRequestDto);

    /**
     *模型版本
     * @param modelCode 模型代码
     * @return 模型版本实体
     */
    List<ModelVersionEntity> getModelVersion(String modelCode);

    /**
     * 模型原理
     * @param modelCode 模型代码
     * @return 模型流程
     */
    List<ModelProcessVo> getModelProcess(String modelCode);

    /**
     * 模型参考指引
     * 目前只有：
     * HitNotCheck（中控未查验模型）
     * ControlDeleteOrder（解控前删单模型）
     * FinalClearance（报关未出结关放行模型）
     * TravelDriveway（小车道跟科模型）
     * DrivewayFocus（车道集中模型）
     * GoodsHandle（物品处置模型）
     * DisclosureWork（主动披露稽查分析模型）
     * @param modelCode 模型代码
     * @return 模型指引回参
     */
    List<ModelReferenceVo> getModelReference(String modelCode);

    /**
     * 模型线索撤回
     * @param operateRecordRequestDto  线索处理入参
     * @return 是否撤回成功
     */
    Boolean withdrawClue(OperateRecordRequestDto operateRecordRequestDto);

    /**
     * 查验流程日志数据
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 查验流程日志统一回参
     */
    PageResponse<CheckDetailWorkFlowVo> queryWorkflowDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 申报商品数据
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 申报统一回参
     */
    PageResponse<CheckDetailGoodsVo> queryGoodsDetail(PageResponse<CheckDetailRequestDto> PageResponse, CheckDetailRequestDto checkDetailRequestDto);

    /**
     *实验室数据
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 实验室信息统一回参
     */
    PageResponse<CheckDetailLabVo> queryLabDetail(PageResponse<CheckDetailRequestDto> PageResponse, CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 报关单流程日志数据
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 报关单流程日志统一回参
     */
    PageResponse<CheckDetailEntryWorkFlowVo> queryEntryWorkflowDetail(PageResponse<CheckDetailRequestDto> PageResponse, CheckDetailRequestDto checkDetailRequestDto);

    /**
     *报关单表头
     * @param checkRequestDto  报关单请求入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> getDeclarationHead(CheckSplashedRequestDto checkRequestDto);

    /**
     *报关单表体
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto 报关单请求入参
     * @return  货运查验统一回参
     */
    PageResponse<CheckDetailResponseVo> getDeclarationBody(PageResponse<CheckSplashedRequestDto> PageResponse, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     * 报关单流程
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto  报关单请求入参
     * @return 流程日志回参
     */
    PageResponse<CheckSplashedFlowVo> getWorkFlow(PageResponse<CheckSplashedRequestDto> PageResponse, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     * 布控基本情况表
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto  报关单请求入参
     * @return 货运查验统一回参
     */
    PageResponse<CheckDetailResponseVo> getDeclarationInstr(PageResponse<CheckSplashedRequestDto> PageResponse, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     *查验记录单表头
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto 报关单请求入参
     * @return 货运查验统一回参
     */
    PageResponse<CheckDetailResponseVo> getDeclarationExam(PageResponse<CheckSplashedRequestDto> PageResponse, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     *改派单记录
     * @param checkDetailRequestDto 报关单请求入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> getChangPending(CheckSplashedRequestDto checkDetailRequestDto);

}
