package cn.szhg.api.customsbusiness.service;


import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.HitNotCheckInformation;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckSplashedRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchMachineDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchManDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.*;
import cn.szhg.api.customsbusiness.vo.search.SearchMachineDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchManDetailVo;
import cn.szhg.base.response.PageResponse;

import java.util.List;

/**
 * @author taosen
 */
public interface CheckFacadeService {


    /**
     *固定查询模型监管人数
     * @return 人数
     */
    Long selectPersonName();


    /**
     * 货运散点查询
     * @return 散点详情数据
     */
    List<HeadManifestExam>selectFreightInspection(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 审像散点查询
     * @return 散点详情数据
     */
    List<HeadManifestExam>selectFreightImage(CheckDetailRequestDto checkDetailRequestDto);


    /**
     * 货运查验审批分布详情数据
     */
    List<CheckDetailResponseVo> selectCheckFocusInsApproval(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 连续跟科详情页
     */
     List<HeadManifestExam>selectGoodsFollowDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取中控未查验模型详情数据
     */
    List<CheckDetailResponseVo> selectHitNotCheckDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取中控未查验模型总览页查验记录详情数据
     */
    List<HitNotCheckInformation> selectHitNotCheckInformation(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取查验集中度模型详情数据
     */
    List<CheckDetailResponseVo> selectCheckFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取审像查验集中度模型详情数据
     */
    List<CheckDetailResponseVo> selectImageCheckFocusDetail(CheckDetailRequestDto checkDetailRequestDto);


    /**
     * 获取政治监督模型详情数据
     */
    CheckDetailResponseVo selectPoliticsCheckFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取查验改派集中度模型详情数据
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> selectModifyDistributionFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取解控前删单模型详情数据
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验统一回参
     */
    CheckDetailResponseVo selectControlDeleteOrderDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取查验流程日志数据
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 查验流程日志统一回参
     */
    PageResponse<CheckDetailWorkFlowVo> selectDetailWorkflow(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取报关单流程日志数据
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 报关单流程日志统一回参
     */
    PageResponse<CheckDetailEntryWorkFlowVo> selectDetailEntryWorkflow(PageResponse<CheckDetailRequestDto> PageResponse, CheckDetailRequestDto checkDetailRequestDto);
    /**
     * 获取查验记录异常模型详情数据
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> selectCheckRecordAbnormalDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取结关放行模型详情数据
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> selectFinalClearanceDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取申报商品数据，要分页
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 申报统一回参
     */
    PageResponse<CheckDetailGoodsVo> selectDetailGoods(PageResponse<CheckDetailRequestDto> PageResponse,CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取实验室报告数据，要分页
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 实验室信息统一回参
     */
    PageResponse<CheckDetailLabVo> selectDetailLab(PageResponse<CheckDetailRequestDto> PageResponse,CheckDetailRequestDto checkDetailRequestDto);


    /**
     * 获取许可证详情数据
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 许可证信息统一回参
     */
    List<LicenceSupervisionDataVo> selectLicenceSupervisionData(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取属地查检时效模型详情数据
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> selectTerritorialTimeDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取报关单表头详细数据
     * @param checkRequestDto 报关单请求入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> selectDeclarationHead(CheckSplashedRequestDto checkRequestDto);

    /**
     * 获取报关单表体详细数据
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto 报关单请求入参
     * @return 货运查验统一回参
     */
    PageResponse<CheckDetailResponseVo> selectDeclarationBody(PageResponse<CheckSplashedRequestDto> PageResponse, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     * 获取报关单流程详细数据
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto 报关单请求入参
     * @return 流程日志回参
     */
    PageResponse<CheckSplashedFlowVo> selectWorkFlow(PageResponse<CheckSplashedRequestDto> PageResponse, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     * 布控基本情况表
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto  报关单请求入参
     * @return 货运查验统一回参
     */
    PageResponse<CheckDetailResponseVo> selectDeclarationInstr(PageResponse<CheckSplashedRequestDto> PageResponse, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     * 查验记录单
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto 报关单请求入参
     * @return 货运查验统一回参
     */
    PageResponse<CheckDetailResponseVo> selectDeclarationExam(PageResponse<CheckSplashedRequestDto> PageResponse, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     * 改派单
     * @param checkDetailRequestDto 报关单请求入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> selectChangPending(CheckSplashedRequestDto checkDetailRequestDto);


    /**
     * 虚拟实体数据
     * @param checkDetailRequestDto 报关单请求入参
     * @return 虚拟实体统一回参
     */
    VirtualVo selectVirtualDate(CheckDetailRequestDto checkDetailRequestDto);


    /**
     * 查验改派详情（查验集中度总览页）
     * @param manifestIdList 舱单list
     * @param entryIdList 报关单list
     * @return 查验改派详情（查验集中度总览页）
     */
    List<ReassignmentVo> selectReassignment(List<String> manifestIdList,List<String> entryIdList);

    /**
     * 人工查验
     * @param searchManDetailRequestDto 人工查验入参
     * @return 人工查验回参（带商品）
     */
    PageResponse<SearchManDetailVo> manCheckDataList(SearchManDetailRequestDto searchManDetailRequestDto);

    /**
     *   人工查验
     * @param searchManDetailRequestDto 人工查验入参
     * @return 人工查验回参（不带商品）
     */
    PageResponse<SearchManDetailVo> manCheckData(SearchManDetailRequestDto searchManDetailRequestDto);

    /**
     * 机检查验
     * @param searchManDetailRequestDto 机检查验入参
     * @return 机检查验回参
     */
    PageResponse<SearchMachineDetailVo> machineCode(SearchMachineDetailRequestDto searchManDetailRequestDto);
}
