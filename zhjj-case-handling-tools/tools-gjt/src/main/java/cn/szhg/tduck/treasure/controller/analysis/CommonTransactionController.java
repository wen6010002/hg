package cn.szhg.tduck.treasure.controller.analysis;

import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.treasure.constants.enums.commonTransaction.NameType;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.service.analysis.CommonTransactionService;
import cn.szhg.tduck.treasure.vo.commonTrader.TransactionJointVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 共同交易
 *
 * @author lc
 * @since 2023-12-04 15:06:17
 */
@Tag(name = "关纪通-共同交易")
@RequiredArgsConstructor
@RestController
@RequestMapping("/common/transaction")
public class CommonTransactionController {

    private final CommonTransactionService commonTransactionService;

    /**
     * 共同交易-本方名称名称远程搜索
     */
    @Operation(summary = "共同交易-本方名称名称远程搜索")
    @GetMapping("/page/search/benName")
    public Result<?> listBenName(String caseId,String name) {
        return Result.success(commonTransactionService.listPeople(caseId,name,NameType.MYSELF));
    }
    /**
     * 共同交易-共同交易对手名称远程搜索
     */
    @Operation(summary = "共同交易-共同交易对手名称远程搜索")
    @GetMapping("/page/search/tradingCounterpartyName")
    public Result<?> listTradingCounterpartyName(String caseId,String name) {
        return Result.success(commonTransactionService.listPeople(caseId,name,NameType.OPPONENT));
    }

    /**
     * 共同交易-分页查询 transactionInfoService.pageQueryJointTransactionSummary(page,vo)
     */
    @Operation(summary = "共同交易-分页查询")
    @GetMapping("/page/jointTransaction")
    public Result<?> pageQueryJointTransactionSummary(Page<TransactionJointVO> page, TransactionJointVO vo) {
        return Result.success(commonTransactionService.pageQueryJointTransactionSummary(page,vo));
    }


    /**
     * 共同交易----更多信息 transactionInfoService.pageQueryJointTransactionMore(page,vo)
     */
    @Operation(summary = "共同交易----更多信息")
    @GetMapping("/more/page/jointTransaction")
    public Result<?> pageQueryJointTransactionSummaryMore(Page<TreasureTransactionEntity> page, TransactionJointVO vo) {
        return Result.success(commonTransactionService.pageQueryJointTransactionMore(page,vo));
    }


    /**
     * 共同交易-导出银行流水交易信息列表 transactionInfoService.exportExcel(vo);
     */
    @Operation(summary = "导出银行流水交易信息列表-共同交易-列表查询")
    @Log(title = "数据宝典-流水交易", businessType = BusinessType.EXPORT)
    @PostMapping("/export/jointTransaction")
    public void exportJointTransaction(@RequestBody TransactionJointVO vo) {
        commonTransactionService.exportExcel(vo);
    }



    /**
     * 共同交易-关系图谱（没有账号信息）transactionInfoService.listQueryJointTransactionGraph(vo)
     */
    @Operation(summary = "共同交易-关系图谱（没有账号信息）")
    @GetMapping("/graph/people")
    public Result<?> listPeople(String caseId,String name) {
        return Result.success(commonTransactionService.listPeople(caseId,name,NameType.ALL));
    }


    /**
     * 共同交易-关系图谱（没有账号信息）transactionInfoService.listQueryJointTransactionGraph(vo)
     */
    @Operation(summary = "共同交易-关系图谱（没有账号信息）")
    @GetMapping("/graph/jointTransaction")
    public Result<?> listQueryJointTransactionGraph(TransactionJointVO vo) {
        return Result.success(commonTransactionService.listQueryJointTransactionGraph(vo));
    }

    /**
     * 图谱-点击拓展 CommonTraderObject
     */
    @Operation(summary = "图谱-点击拓展")
    @GetMapping("/graph/more")
    public Result<?> graphMore(TransactionJointVO vo) {
        return Result.success(commonTransactionService.graphMore(vo));
    }



}
