package cn.szhg.tduck.treasure.manage;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.treasure.annotation.Order;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatus1Enum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFilterTypeEnum;
import cn.szhg.tduck.treasure.dto.RepeatDto;
import cn.szhg.tduck.treasure.entity.KeyDatesEntity;
import cn.szhg.tduck.treasure.entity.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.TreasureRuleFilterEntity;
import cn.szhg.tduck.treasure.entity.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.handler.FileTemplateService;
import cn.szhg.tduck.treasure.listener.RepeatListener;
import cn.szhg.tduck.treasure.mapper.TreasureFileMapper;
import cn.szhg.tduck.treasure.service.KeyDatesService;
import cn.szhg.tduck.treasure.service.TreasureAccountService;
import cn.szhg.tduck.treasure.service.TreasureRuleFilterService;
import cn.szhg.tduck.treasure.service.TreasureTransactionService;
import cn.szhg.tduck.treasure.vo.RepeatVo;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;


@Component

// 定义一个过滤器管理器类
public class FilterManager {


    @Autowired
    private TreasureRuleFilterService treasureRuleFilterService;

    @Autowired
    private TreasureTransactionService treasureTransactionService;

    @Autowired
    private TreasureFileMapper treasureFileMapper;

    @Autowired
    private KeyDatesService keyDatesService;

    @Autowired
    private CaffeineUtils caffeineUtils;

    @Autowired
    private TreasureAccountService treasureAccountService;

    @Autowired
    private   ApplicationEventPublisher applicationEventPublisher;


    @Autowired
    private  @Lazy RepeatListener repeatListener;

    // 用于存储过滤器对象的列表
    private final List<FileTemplateService> filters = new ArrayList<>();
    // 过滤器管理器实例对象
    private static volatile FilterManager instance;


    // 构造函数接收一组过滤器类
    public FilterManager() {

        Set<Class<? extends FileTemplateService>> filterClasses = SpringUtil.getBeansOfType(FileTemplateService.class).values().stream().map(bean -> bean.getClass()).collect(Collectors.toSet());

        // 遍历每个过滤器类
        for (Class<? extends FileTemplateService> filterClass : filterClasses) {
            try {
                Order order = filterClass.getAnnotation(Order.class);
                // 如果存在 @Order 注解
                if (order != null) {
                    FileTemplateService fileTemplateService = SpringUtil.getBean(filterClass);
                    // 添加过滤器到列表
                    filters.add(fileTemplateService);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // 根据 @Order 注解的 value 值对过滤器进行排序
        filters.sort(Comparator.comparingInt(fileTemplateService -> fileTemplateService.getClass().getAnnotation(Order.class).value()));
    }





    // 方法接受 参数
    /**
     * 自定义规则匹配
     *
     *
     * */
    public boolean executeFilters(TreasureFileEntity treasureFile) throws Exception {
        List<TreasureRuleFilterEntity> attributeRuleList = treasureRuleFilterService.list(Wrappers.<TreasureRuleFilterEntity>lambdaQuery()
                .eq(TreasureRuleFilterEntity::getFilterType, TreasureFilterTypeEnum.STATEMENT_ATTRIBUTES.getCode()));
        for (FileTemplateService fileTemplateService : filters) {
            List<TreasureTransactionEntity> infoList = fileTemplateService.exportTemplate(treasureFile);
            if (infoList!=null) {// 如果返回 false，则停止执行
                //补全字段
                infoList.forEach(item -> {
                    item.setSourceId(treasureFile.getId());
                    item.setCaseId(treasureFile.getCaseId());
                    item.setStatementAttributes(treasureRuleFilterService.getStatementAttributes(item, attributeRuleList));
                });
                infoList = treasureAccountService.handleCompleteInvalidNameDataByZzh(null, infoList);
                infoList = treasureTransactionService.handleOtherDataToSalaryDataByZzh(treasureFile.getCaseId(), infoList);
                //判断源文件内的数据是否重复
                duplicate(treasureFile.getId(),infoList);
                //发布订阅模式
                RepeatDto repeatDto = new RepeatDto();
                repeatDto.setFileId(treasureFile.getId());
                repeatDto.setInfoList(infoList);
                repeatDto.setCaseId(treasureFile.getCaseId());
                repeatListener.handleEvent(repeatDto);
                return false;
            }
        }
        return true;

    }

//    private void insertByMyself(TreasureFileEntity treasureFile, List<TreasureTransactionEntity> infoList) {
//        //流水属性
//        List<TreasureRuleFilterEntity> attributeRuleList = treasureRuleFilterService.list(Wrappers.<TreasureRuleFilterEntity>lambdaQuery()
//                .eq(TreasureRuleFilterEntity::getFilterType, TreasureFilterTypeEnum.STATEMENT_ATTRIBUTES.getCode()));
//        // 补全字段
//        infoList.forEach(item -> {
//            item.setSourceId(treasureFile.getId());
//            item.setCaseId(treasureFile.getCaseId());
//            item.setStatementAttributes(treasureRuleFilterService.getStatementAttributes(item,attributeRuleList));
//        });
//        int dataNum =infoList.size();
//        //补全重点日期
//        setFestivalDate(infoList);
//
//        //判断源文件内的数据是否重复
//        duplicate(treasureFile.getId(),infoList);
//
//
//        //todo 增加一层过滤，排除掉一些不符合的数据
//        //对手账户名称清洗，排除天猫，京东，淘宝，美团，拼多多，财付通
//        //tradingCounterpartyName
//
//        //对方账号清洗：9位，10位为商户号
//        for (int tmpIndex = 0; tmpIndex < dataNum; tmpIndex += TreasureTransformRuleConstants.BATCH_INSERT_NUM) {
//            int tmpLen = tmpIndex + TreasureTransformRuleConstants.BATCH_INSERT_NUM;
//            tmpLen = Math.min(tmpLen, dataNum);
//            treasureTransactionService.saveBatch(infoList.subList(tmpIndex, tmpLen));
//        }
//
//        if ((!treasureFile.getStatus().equals(TreasureFileStatusEnum.FILE_DUPLICATE.getCode()))&&(!treasureFile.getFileStatus().equals(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode()))){
//            treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
//            treasureFile.setRemarks("提取成功");
//            treasureFileMapper.updateById(treasureFile);
//        }
//        //对已存储在数据库中流水数据的名称和交易对方名称进行数据补全
//        treasureAccountService.handleCompleteInvalidNameData(null);
//        //                对流水属性进行补全
//        treasureTransactionService.handleOtherDataToSalaryData(treasureFile.getCaseId());
//
//    }

    /**
     * 判断源文件数据是否重复
     * @param fileId
     * @param infoList
     */

    private void duplicate( String fileId, List<TreasureTransactionEntity> infoList) {
        TreasureFileEntity treasureFile = treasureFileMapper.selectById(fileId);
        HashMap<String, List<TreasureTransactionEntity>> hashMap = new HashMap<>();
        for (TreasureTransactionEntity treasureTransactionEntity : infoList) {
            String key = treasureTransactionEntity.getHashMix().toString()+treasureTransactionEntity.getHashHf().toString();
            if (hashMap.containsKey(key)){
                hashMap.get(key).add(treasureTransactionEntity);
            }else{
                hashMap.put(key, new ArrayList<>(Collections.singletonList(treasureTransactionEntity)));
            }
        }
        List<RepeatVo> repeatInfoList = new ArrayList<>();
        hashMap.forEach((key, value) -> {
            if (value.size()>1){
                RepeatVo repeatVo = new RepeatVo();
                repeatVo.setChildren(new ArrayList<>());
                for (int i = 0; i < value.size(); i++) {
                    if (i==0){
                        BeanUtil.copyProperties(value.get(i),repeatVo);
                    }else{
                        List<TreasureTransactionEntity> children = repeatVo.getChildren();
                        children.add(value.get(i));
                    }
                }
                repeatInfoList.add(repeatVo);
            }
        });

        if (ObjectUtil.isNotNull(repeatInfoList)&& !repeatInfoList.isEmpty()){
            caffeineUtils.put("file"+fileId,repeatInfoList);
            treasureFile.setFileStatus(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode());
            treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
            treasureFile.setRemarks("数据重复,请确定数据是否替换或保留原数据");
            treasureFileMapper.updateById(treasureFile);
        }
    }

    public void setFestivalDate(List<TreasureTransactionEntity> infoList) {
        List<KeyDatesEntity> keyDatesEntities = keyDatesService.list();
        for (TreasureTransactionEntity treasureTransactionEntity : infoList) {
            if (treasureTransactionEntity.getTradingTime()==null){
                continue;
            }
            //用DateUtil获取日期
            LocalDate localDate = treasureTransactionEntity.getTradingTime().toLocalDate();
            //判断其是不是在某个节假日内
            List<KeyDatesEntity> keyDatesEntityList = keyDatesEntities.stream().filter(item -> item.getStartDate().isBefore(localDate) && item.getEndDate().isAfter(localDate)).collect(Collectors.toList());
            String importDate="";
            for (KeyDatesEntity keyDatesEntity : keyDatesEntityList){
                if (importDate.equals("")){
                    importDate=keyDatesEntity.getFestivalName();
                }
                else{
                    importDate=importDate+","+keyDatesEntity.getFestivalName();
                }
            }
            treasureTransactionEntity.setImportantDate(importDate);

        }
    }


}
