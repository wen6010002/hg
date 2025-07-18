package cn.szhg.api.customsbusiness.service;



import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.HitNotCheckInformation;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckSplashedRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchMachineDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchManDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.*;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;


import java.util.List;

/**
 * @author taosen
 */
public interface CheckFacadeService {


    /**
     *固定查询模型监管人数
     * @return 人数
     */
    Integer selectPersonName();


    /**
     * 货运散点查询
     * @return
     */
    List<HeadManifestExam>selectFreightInspection(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 审像散点查询
     * @return
     */
    List<HeadManifestExam>selectFreightImage(CheckDetailRequestDto checkDetailRequestDto);


    /**
     * 货运查验审批分布详情数据
     */
    List<CheckDetailResponseVo> selectCheckFocusInsApproval(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 连续跟科详情页
     * @return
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
     * @param checkDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> selectModifyDistributionFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取解控前删单模型详情数据
     * @param checkDetailRequestDto
     * @return
     */
    CheckDetailResponseVo selectControlDeleteOrderDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取查验流程日志数据
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailWorkFlowVo> selectDetailWorkflow(Page<CheckDetailRequestDto> page,CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取报关单流程日志数据
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailEntryWorkFlowVo> selectDetailEntryWorkflow(Page<CheckDetailRequestDto> page, CheckDetailRequestDto checkDetailRequestDto);
    /**
     * 获取查验记录异常模型详情数据
     * @param checkDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> selectCheckRecordAbnormalDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取结关放行模型详情数据
     * @param checkDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> selectFinalClearanceDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取申报商品数据，要分页
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailGoodsVo> selectDetailGoods(Page<CheckDetailRequestDto> page,CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取实验室报告数据，要分页
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailLabVo> selectDetailLab(Page<CheckDetailRequestDto> page,CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取属地查检时效模型详情数据
     * @param checkDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> selectTerritorialTimeDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取报关单表头详细数据
     * @param checkRequestDto
     * @return
     */
    List<CheckDetailResponseVo> selectDeclarationHead(CheckSplashedRequestDto checkRequestDto);

    /**
     * 获取报关单表体详细数据
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailResponseVo> selectDeclarationBody(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     * 获取报关单流程详细数据
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckSplashedFlowVo> selectWorkFlow(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     * 布控基本情况表
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailResponseVo> selectDeclarationInstr(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     * 查验记录单
     * @param page
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailResponseVo> selectDeclarationExam(Page<CheckSplashedRequestDto> page, CheckSplashedRequestDto checkDetailRequestDto);

    /**
     * 改派单
     * @param checkDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> selectChangPending(CheckSplashedRequestDto checkDetailRequestDto);


    /**
     * 虚拟实体数据
     * @param checkDetailRequestDto
     * @return
     */
    VirtualVo selectVirtualDate(CheckDetailRequestDto checkDetailRequestDto);


    /**
     * 查验改派详情（查验集中度总览页）
     * @param manifestIdList 舱单list
     * @param entryIdList 报关单list
     * @return
     */
    List<ReassignmentVo> selectReassignment(List<String> manifestIdList,List<String> entryIdList);


    Page<HeadManifestExam> manCheckDataList(Page<SearchManDetailRequestDto> page, SearchManDetailRequestDto searchManDetailRequestDto);

    Page<HeadManifestExam> manCheckData(Page<SearchManDetailRequestDto> page, SearchManDetailRequestDto searchManDetailRequestDto);

    Page<HeadManifestExam> machineCode(Page<SearchMachineDetailRequestDto> page, SearchMachineDetailRequestDto searchManDetailRequestDto);
}
