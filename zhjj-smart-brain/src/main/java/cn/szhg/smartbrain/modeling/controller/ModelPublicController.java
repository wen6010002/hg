package cn.szhg.smartbrain.modeling.controller;

import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckSplashedRequestDto;
import cn.szhg.api.customsbusiness.vo.check.*;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.HandlingCluesRequestDto;
import cn.szhg.smartbrain.modeling.dto.OperateRecordRequestDto;
import cn.szhg.smartbrain.modeling.entity.ModelVersionEntity;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.vo.ModelProcessVo;
import cn.szhg.smartbrain.modeling.vo.ModelReferenceVo;
import cn.szhg.smartbrain.modeling.vo.OperateRecordVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 模型公共模块
 */
@RequestMapping("ModelAnalysis")
@RestController
@RequiredArgsConstructor
public class ModelPublicController {


    private final ModelPublicService modelPublicService;

    /**
     * 线索处理查看历史记录
     * @return 线索处理回参
     */
    @PostMapping("/getHistoryResult")
    public ResponseEntity<List<OperateRecordVo>> getHistoryResult(@Validated @RequestBody OperateRecordRequestDto operateRecordRequestDto) {
        return ResponseEntity.ok(modelPublicService.getHistoryResult(operateRecordRequestDto));
    }

    /**
     * 线索处理
     * 0  已处理
     * 1  未处理
     * 2  了结
     * 3  转核实
     * 4  重点关注
     * 5  暂存
     * @return 是否处理
     */
    @PostMapping("/HandlingClues")
    public ResponseEntity<Boolean> HandlingClues(@Validated @RequestBody HandlingCluesRequestDto handlingCluesRequestDto) {
        return ResponseEntity.ok(modelPublicService.HandlingClues(handlingCluesRequestDto));
    }

    /**
     * 模型版本
     * @return 模型版本实体
     */
    @GetMapping("/getModelVersion")
    public ResponseEntity<List<ModelVersionEntity>> getModelVersion(@RequestParam("modelCode") String modelCode ) {
        return ResponseEntity.ok(modelPublicService.getModelVersion(modelCode));
    }


    /**
     * 模型原理
     * @return 模型流程
     */
    @GetMapping("/getModelProcess")
    public ResponseEntity<List<ModelProcessVo>> getModelProcess(@RequestParam("modelCode") String modelCode) {
        return ResponseEntity.ok(modelPublicService.getModelProcess(modelCode));
    }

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
     * @return 模型指引回参
     */
    @GetMapping("/getModelReference")
    public ResponseEntity<List<ModelReferenceVo>> getModelReference(@RequestParam("modelCode") String modelCode) {
        return ResponseEntity.ok(modelPublicService.getModelReference(modelCode));
    }

    /**
     * 模型线索撤回
     * @return 是否撤回
     */

    @PostMapping("/withDrawClue")
    public ResponseEntity<Boolean> withdrawClue(@Validated @RequestBody OperateRecordRequestDto operateRecordRequestDto) {
        return ResponseEntity.ok(modelPublicService.withdrawClue(operateRecordRequestDto));
    }

    /**
     * 查验流程日志数据
     * @return 查验流程日志统一回参
     */
    @PostMapping ("/getDetailWorkflow")
    public ResponseEntity<PageResponse<CheckDetailWorkFlowVo>> queryWorkflowDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(modelPublicService.queryWorkflowDetail(checkDetailRequestDto));
    }


    /**
     * 报关单流程日志数据
     * @return 报关单流程日志统一回参
     */
    @PostMapping ("/getDetailEntryWorkflow")
    public ResponseEntity<PageResponse<CheckDetailEntryWorkFlowVo>> queryEntryWorkflowDetail(PageResponse<CheckDetailRequestDto> PageResponse, @RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(modelPublicService.queryEntryWorkflowDetail(PageResponse,checkDetailRequestDto));
    }


    /**
     * 申报商品数据
     * @return 申报统一回参
     */
    @PostMapping ("/getDetailGoods")
    public ResponseEntity<PageResponse<CheckDetailGoodsVo>> queryGoodsDetail(PageResponse<CheckDetailRequestDto> PageResponse, @RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(modelPublicService.queryGoodsDetail(PageResponse,checkDetailRequestDto));
    }


    /**
     * 实验室数据
     * @return 实验室信息统一回参
     */
    @PostMapping ("/getDetailLab")
    public ResponseEntity<PageResponse<CheckDetailLabVo>> queryLabDetail(PageResponse<CheckDetailRequestDto> PageResponse, @RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(modelPublicService.queryLabDetail(PageResponse,checkDetailRequestDto));
    }

    /**
     * 报关单表头
     * @param checkRequestDto 报关单请求入参
     * @return  货运查验统一回参
     */
    @PostMapping("/getDeclarationHead")
    public ResponseEntity<List<CheckDetailResponseVo>> getDeclarationHead(@RequestBody CheckSplashedRequestDto checkRequestDto){
        Integer resKey=checkRequestDto.getResKey();
        if(resKey==null){checkRequestDto.setResKey(0);}
        return ResponseEntity.ok(modelPublicService.getDeclarationHead(checkRequestDto));
    }

    /**
     * 报关单表体
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto 报关单请求入参
     * @return 货运查验统一回参
     */
    @PostMapping("/getDeclarationBody")
    public ResponseEntity<PageResponse<CheckDetailResponseVo>> getDeclarationBody(PageResponse<CheckSplashedRequestDto> PageResponse, @RequestBody CheckSplashedRequestDto checkDetailRequestDto){
        return ResponseEntity.ok(modelPublicService.getDeclarationBody(PageResponse,checkDetailRequestDto));
    }

    /**
     * 报关单流程
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto  报关单请求入参
     * @return 流程日志回参
     */
    @PostMapping("/getWorkFlow")
    public ResponseEntity<PageResponse<CheckSplashedFlowVo>> getWorkFlow(PageResponse<CheckSplashedRequestDto> PageResponse, @RequestBody CheckSplashedRequestDto checkDetailRequestDto){
        return ResponseEntity.ok(modelPublicService.getWorkFlow(PageResponse,checkDetailRequestDto));
    }

    /**
     * 布控基本情况表
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto 报关单请求入参
     * @return  货运查验统一回参
     */
    @PostMapping("/getDeclarationInstr")
    public ResponseEntity<PageResponse<CheckDetailResponseVo>> getDeclarationInstr(PageResponse<CheckSplashedRequestDto>PageResponse,  @RequestBody CheckSplashedRequestDto checkDetailRequestDto){
        return ResponseEntity.ok(modelPublicService.getDeclarationInstr(PageResponse,checkDetailRequestDto));
    }

    /**
     * 查验记录单表头
     * @param PageResponse 分页参数
     * @param checkDetailRequestDto 报关单请求入参
     * @return 货运查验统一回参
     */
    @PostMapping("/getDeclarationExam")
    public ResponseEntity<PageResponse<CheckDetailResponseVo>> getDeclarationExam(PageResponse<CheckSplashedRequestDto>PageResponse,@RequestBody CheckSplashedRequestDto checkDetailRequestDto){
        return ResponseEntity.ok(modelPublicService.getDeclarationExam(PageResponse,checkDetailRequestDto));
    }

    /**
     * 改派单记录
     * @param checkDetailRequestDto 报关单请求入参
     * @return 货运查验统一回参
     */
    @PostMapping("/getChangPending")
   public ResponseEntity<List<CheckDetailResponseVo>> getChangPending(@RequestBody CheckSplashedRequestDto checkDetailRequestDto){
        return ResponseEntity.ok(modelPublicService.getChangPending(checkDetailRequestDto));
   }

}
