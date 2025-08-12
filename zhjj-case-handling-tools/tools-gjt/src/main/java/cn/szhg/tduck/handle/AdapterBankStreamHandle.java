package cn.szhg.tduck.handle;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.constants.CaffeineConstants;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.dto.ExcelHeadDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class AdapterBankStreamHandle {

    private final CaffeineUtils caffeineUtils;

    public List<TreasureTransactionEntity> getDataList(TreasureFileEntity treasureFile, TreasureRuleTransformEntity treasureRuleTransformEntity){
        ExcelHeadDto excelHeadDto = (ExcelHeadDto) caffeineUtils.get(CaffeineConstants.EXCEL_HEAD_DTO+treasureFile.getId());
        Map<String,String> ruleMap= treasureRuleTransformEntity.getRuleDict();
        String name= (String) caffeineUtils.get(CaffeineConstants.ADAPTER+treasureFile.getId());
        List<TreasureTransactionEntity> transactionInfoList=new ArrayList<>();
        if(name.equals(CaffeineConstants.SHENZHEN_NONGSHANG)){
            transactionInfoList=HandleShenZhenNongShang(treasureFile,excelHeadDto,ruleMap);
        }else if(name.equals(CaffeineConstants.PINGAN)){
            transactionInfoList=HandlePingAn(treasureFile,excelHeadDto,ruleMap);
        }else if(name.equals(CaffeineConstants.JIANGSU)){
            transactionInfoList=HandleJiangSu(treasureFile,excelHeadDto,ruleMap);
        }else if(name.equals(CaffeineConstants.NANYUE)){
            transactionInfoList=HandleNanYue(treasureFile,excelHeadDto,ruleMap);
        }else if(name.equals(CaffeineConstants.NINGBO)){
            transactionInfoList=HandleNingBo(treasureFile,excelHeadDto,ruleMap);
        }else if(name.equals(CaffeineConstants.JIANGSHE)){
            transactionInfoList=HandleJianshe(treasureFile,excelHeadDto,ruleMap);
        }else if(name.equals(CaffeineConstants.MINGSHENG)){
            transactionInfoList=HandleMingSheng(treasureFile,excelHeadDto,ruleMap);
        }
        return transactionInfoList;
    }

    private List<TreasureTransactionEntity> HandleMingSheng(TreasureFileEntity treasureFile, ExcelHeadDto excelHeadDto, Map<String, String> ruleMap) {
        List<TreasureTransactionEntity> transactionInfoList = CommonExtractData(treasureFile, excelHeadDto, ruleMap);
        String name = excelHeadDto.getConstantHeadMap().get(ruleMap.get(TreasureTransformRuleConstants.NAME));
        String currentCard = excelHeadDto.getConstantHeadMap().get(ruleMap.get(TreasureTransformRuleConstants.CURRENT_CARD));

        transactionInfoList.forEach(item -> {
            if (StrUtil.isNotBlank(name)) item.setName(name);
            if (StrUtil.isNotBlank(currentCard)) item.setName(currentCard);
        });

        return transactionInfoList;
    }

    private List<TreasureTransactionEntity> HandleJianshe(TreasureFileEntity treasureFile, ExcelHeadDto excelHeadDto, Map<String, String> ruleMap) {
        Map<String,List<Integer>> dictReflectMap = TransactionExcelUtils.getDictReflectMap(ruleMap, excelHeadDto.getExcelHeadMap());
        List<TreasureTransactionEntity> transactionInfoList = new ArrayList<>();
        try(InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath())){
            for(int i = 0; i < excelHeadDto.getStartCellList().size(); i++){
                try{
                    Integer startCell = excelHeadDto.getStartCellList().get(i);
                    Integer endCell = (i < excelHeadDto.getStartCellList().size() - 1) ? excelHeadDto.getStartCellList().get(i + 1) : transactionInfoList.size();
                    List<TreasureTransactionEntity> treasureTransactionEntities = TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple1(inputStream,
                            treasureFile.getFileName(),
                            dictReflectMap,
                            startCell,
                            endCell);
                    int currentIndex = excelHeadDto.getStartCellList().get(i); // 当前处理的交易记录索引
                    List<Map<String, String>> constantHeads = excelHeadDto.getConstantHeadList();

                    String name = getSafeValue(constantHeads.get(i), ruleMap, TreasureTransformRuleConstants.NAME);
                    String currentCount = getSafeValue(constantHeads.get(i), ruleMap, TreasureTransformRuleConstants.CURRENT_COUNT);
                    String currentCard = getSafeValue(constantHeads.get(i), ruleMap, TreasureTransformRuleConstants.CURRENT_CARD);
                    currentCard = currentCard.length() < 5 ? "" : currentCard;

                    for (int j = currentIndex; j < currentIndex + (endCell - startCell); j++) {
                        TreasureTransactionEntity entity = transactionInfoList.get(j);
                        if (entity.getAmount() == null) {
                            continue; // 跳过金额为空的记录
                        }
                        entity.setName(name);
                        entity.setCurrentCount(currentCount);
                        entity.setCurrentCard(currentCard);
                        treasureTransactionEntities.add(entity);
                    }
                    transactionInfoList.addAll(treasureTransactionEntities);
                } catch (Exception e) {
                    // 记录异常并继续处理下一个循环
                    System.out.println("处理第" + i + "个数据块时发生异常: " + e.getMessage());

                    continue; // 继续处理下一个数据块
                }
            }
        } catch (Exception e) {
            System.out.println("导出模板失败，文件路径" + treasureFile.getFilePath() + e);
        }
        return transactionInfoList;
    }


    private String getSafeValue(Map<String, String> head, Map<String, String> ruleMap, String key) {
        String mapKey = ruleMap.get(key);
        return mapKey != null && head.containsKey(mapKey) ? head.get(mapKey) : "";
    }



    private List<TreasureTransactionEntity> HandleJiangSu(TreasureFileEntity treasureFile, ExcelHeadDto excelHeadDto, Map<String, String> ruleMap) {
        List<TreasureTransactionEntity> transactionList = CommonExtractData(treasureFile, excelHeadDto, ruleMap);
        String nameKey = ruleMap.get(TreasureTransformRuleConstants.NAME);
        String countKey = ruleMap.get(TreasureTransformRuleConstants.CURRENT_COUNT);

        Map<String, String> constantMap = excelHeadDto.getConstantHeadMap();
        String accountName = ObjectUtil.isNotEmpty(nameKey) ? constantMap.get(nameKey) : null;
        String accountNumber = ObjectUtil.isNotEmpty(countKey) ? constantMap.get(countKey) : null;

        transactionList.forEach(item -> {
            item.setName(accountName);
            item.setCurrentCount(accountNumber);
        });
        return transactionList;
    }

    private List<TreasureTransactionEntity> HandleNanYue(TreasureFileEntity treasureFile, ExcelHeadDto excelHeadDto, Map<String, String> ruleMap) {
       List<TreasureTransactionEntity> transactionInfoList = CommonExtractData(treasureFile, excelHeadDto, ruleMap);

       String name=excelHeadDto.getConstantHeadMap().get(ruleMap.get(TreasureTransformRuleConstants.NAME));
       String currentCount=excelHeadDto.getConstantHeadMap().get(ruleMap.get(TreasureTransformRuleConstants.CURRENT_COUNT));
       transactionInfoList.forEach(item->{
           item.setName(name);
           item.setCurrentCount(currentCount);
       });
       return transactionInfoList;
    }

    private List<TreasureTransactionEntity> HandleNingBo(TreasureFileEntity treasureFile, ExcelHeadDto excelHeadDto, Map<String, String> ruleMap) {
        List<TreasureTransactionEntity> transactionList = CommonExtractData(treasureFile, excelHeadDto, ruleMap);
        String currentCount=ruleMap.get(TreasureTransformRuleConstants.CURRENT_COUNT);
        String currentCard=ruleMap.get(TreasureTransformRuleConstants.CURRENT_CARD);
        String transactionProxyName=ruleMap.get(TreasureTransformRuleConstants.TRANSACTION_PROXY_NAME);
        String tradingCountIdCard=ruleMap.get(TreasureTransformRuleConstants.TRADING_COUNTERPARTY_ID_CARD);


        Map<String,String>constantHeadMap=excelHeadDto.getConstantHeadMap();

        String currentCountValue= ObjectUtil.isNotEmpty(currentCount)?constantHeadMap.get(currentCount):null;
        String currentCardValue=ObjectUtil.isNotEmpty(currentCard)?constantHeadMap.get(currentCard):null;
        String transactionProxyNameValue=ObjectUtil.isNotEmpty(transactionProxyName)?constantHeadMap.get(transactionProxyName):null;
        String tradingCountIdCardValue=ObjectUtil.isNotEmpty(tradingCountIdCard)?constantHeadMap.get(tradingCountIdCard):null;

        transactionList.forEach(item->{
            item.setCurrentCount(currentCountValue);
            item.setCurrentCard(currentCardValue);
            item.setTransactionProxyName(transactionProxyNameValue);
            item.setTradingCounterpartyIdCard(tradingCountIdCardValue);
        });
        return transactionList;
    }

    public List<TreasureTransactionEntity> CommonExtractData(TreasureFileEntity treasureFile,ExcelHeadDto excelHeadDto, Map<String,String> ruleMap){
        Map<String, List<Integer>> dictReflectMap= TransactionExcelUtils.getDictReflectMap(ruleMap,excelHeadDto.getExcelHeadMap());
        InputStream inputStream= OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
        List<TreasureTransactionEntity> transactionInfoList= TransactionExcelUtils.getTransactionInfoListByReadExcelMultiple1(inputStream, treasureFile.getFileName(), dictReflectMap, excelHeadDto.getStartCell(),null);
        return transactionInfoList;
    }

    private List<TreasureTransactionEntity> HandlePingAn(TreasureFileEntity treasureFile, ExcelHeadDto excelHeadDto, Map<String, String>ruleMap) {
        List<TreasureTransactionEntity> transactionInfoList = CommonExtractData(treasureFile, excelHeadDto, ruleMap);
        String name = excelHeadDto.getConstantHeadMap().get(ruleMap.get(TreasureTransformRuleConstants.NAME));
        String currentCount = excelHeadDto.getConstantHeadMap().get(ruleMap.get(TreasureTransformRuleConstants.CURRENT_COUNT));

        transactionInfoList.forEach(item -> {
            item.setName(name);
            item.setCurrentCount(currentCount);
        });
        return transactionInfoList;
    }

    private List<TreasureTransactionEntity> HandleShenZhenNongShang(TreasureFileEntity treasureFile, ExcelHeadDto excelHeadDto,Map<String,String> ruleMap) {
        List<TreasureTransactionEntity> transactionInfoList = CommonExtractData(treasureFile, excelHeadDto, ruleMap);
        String name = excelHeadDto.getConstantHeadMap().get(ruleMap.get(TreasureTransformRuleConstants.NAME));
        String currentCount = excelHeadDto.getConstantHeadMap().get(ruleMap.get(TreasureTransformRuleConstants.CURRENT_COUNT));
        transactionInfoList.forEach(item -> {
            item.setName(name);
            item.setCurrentCount(currentCount);
        });
        return transactionInfoList;
    }
}
