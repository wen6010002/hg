package cn.szhg.tduck.treasure.service.impl;

import cn.szhg.tduck.treasure.entity.TreasureGptAnalysisDTO;
import cn.szhg.tduck.treasure.service.TreasureGptService;


import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * TreasureGptServiceImpl
 *
 * @author WuChaoRun
 * @createTime 2025/2/24 15:15:45
 */
@Service
public class TreasureGptServiceImpl implements TreasureGptService {

//    @Autowired
//    private GptService gptService;
//
//
//
//
//    @Override
//    public String getResponse(TreasureGptAnalysisDTO param) {
//        List<String> promptList = param.getItems().stream().map(item -> {
//            String s = "";
//            if ("进".equals(item.getBorrowFlag())) {
//                s = "%s转账给%s%d次共%s元".formatted(item.getTradingCounterpartyName(), item.getName(), item.getTradeCount(), item.getTradeSumAmount());
//            } else if ("出".equals(item.getBorrowFlag())) {
//                s = "%s转账给%s%d次共%s元".formatted(item.getName(), item.getTradingCounterpartyName(), item.getTradeCount(), item.getTradeSumAmount());
//
//            }
//            return s;
//        }).filter(StringUtils::isNotBlank).toList();
//        if (CollectionUtils.isEmpty(promptList)) {
//            throw new RuntimeException("传入数据为空");
//        }
//        String dataString = StringUtils.join(promptList, ",");
//        String des = "你是一个深圳海关的数据分析员,请根据以下交易流水，分析其中的人员信息关系，以下是数据信息：";
//
//        return gptService.getResponse(des+dataString);
//    }


    @Override
    public String getResponse(TreasureGptAnalysisDTO param) {
        return "";
    }
}
