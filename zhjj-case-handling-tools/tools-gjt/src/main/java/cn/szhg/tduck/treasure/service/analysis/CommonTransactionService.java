package cn.szhg.tduck.treasure.service.analysis;


import cn.szhg.tduck.treasure.constants.enums.commonTransaction.NameType;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.vo.commonTrader.CommonTraderObject;
import cn.szhg.tduck.treasure.vo.commonTrader.TransactionJointVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 流水数据分析-共同交易
 *
 * @author tduck
 * &#064;date  2024-03-25 14:05:53
 */
public interface CommonTransactionService {


    /**
     * 共同交易-分页查询*
     *
     * @param page          分页对象
     * @param vo        查询参数
     * @return 分页查询结果
     */
    Page<TransactionJointVO> pageQueryJointTransactionSummary(Page<TransactionJointVO> page, TransactionJointVO vo);


    /**
     * 共同交易-更多详情对话框-分页查询*
     *
     * @param page          分页对象
     * @param vo        查询参数
     * @return 分页查询结果
     */
    Page<TreasureTransactionEntity> pageQueryJointTransactionMore(Page<TreasureTransactionEntity> page, TransactionJointVO vo);


    /**
     * 共同交易-导出数据
     *
     * @param vo        查询参数
     */
    void exportExcel(TransactionJointVO vo);


    /**
     * 共同交易-查询图谱
     *
     * @param vo        查询参数
     * @return 交易关系
     */
    Map<String, Object> listQueryJointTransactionGraph(TransactionJointVO vo);

    /**
     * 共同交易-查询图谱个人拓展
     *
     * @param vo  需要查询的人和caseId
     * @return 与此人的交易关系
     */
    List<List<String>> graphMore(TransactionJointVO vo);


    /**
     * 共同交易-获取图谱中的人的选项
     *
     * @param name  需要查询的人
     * @return 与此人的交易关系
     */
    List<String> listPeople(String caseId, String name,NameType type);
}
