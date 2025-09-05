package cn.szhg.tduck.adapter.bankStream;


import cn.hutool.extra.spring.SpringUtil;
import cn.szhg.tduck.adapter.bankStream.impl.NingBoFileTemplateAdapter;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.treasure.annotation.Order;
import cn.szhg.tduck.treasure.constants.CaffeineConstants;
import cn.szhg.tduck.treasure.constants.enums.filter.TreasureFilterTypeEnum;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleFilterEntity;
import cn.szhg.tduck.treasure.service.rule.TreasureRuleFilterService;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

// 定义一个过滤器管理器类
@Slf4j
@Component
public class FilterManager {


    @Resource
    private TreasureRuleFilterService treasureRuleFilterService;


    // 用于存储排序后的过滤器对象
    private final List<BankStreamTemplateAdapter> filters = new ArrayList<>();

 /*   @Resource
    private CaffeineUtils caffeineUtils;
*/


    // 构造函数：自动加载所有 BankStreamTemplateAdapter 的实现类并排序
    public FilterManager() {
        @NotNull Set<? extends Class<?>> filterClasses = SpringUtil.getBeansOfType(BankStreamTemplateAdapter.class)
                .values().stream()
                .map(Object::getClass)
                .collect(Collectors.toSet());

        for (Class<?> filterClass : filterClasses) {
            try {
                if (filterClass.isAnnotationPresent(Order.class)) {
                    BankStreamTemplateAdapter BankStreamTemplateAdapter = (BankStreamTemplateAdapter) SpringUtil.getBean(filterClass);
                    filters.add(BankStreamTemplateAdapter);
                }
            } catch (Exception e) {
                log.error("加载过滤器失败: {}", filterClass.getName(), e);
            }
        }

        // 根据 @Order 注解排序
        filters.sort(Comparator.comparingInt(f -> f.getClass().getAnnotation(Order.class).value()));
    }



    /**
     * 执行所有过滤器，尝试匹配模板
     *
     * @param treasureFile 文件实体
     * @return 匹配成功返回 Optional<List<TreasureTransactionEntity>>，否则为空
     */
    public Boolean executeFilters(TreasureFileEntity treasureFile) {
        List<TreasureRuleFilterEntity> attributeRuleList = getAttributeRuleList();

        for (BankStreamTemplateAdapter BankStreamTemplateAdapter : filters) {
            try {
                boolean matchExcelHead = BankStreamTemplateAdapter.matchTemplate(treasureFile);
                if (matchExcelHead== true) {
                    log.info("匹配成功，使用过滤器: {}", BankStreamTemplateAdapter.getClass().getSimpleName());
                    System.out.println("匹配成功,使用过滤器"+ BankStreamTemplateAdapter.getClass().getSimpleName()+"文件名字"+treasureFile.getSheetName());
                  /*  if(BankStreamTemplateAdapter.getClass().equals(NingBoFileTemplateAdapter.class)&& CaffeineConstants.ADAPTER+treasureFile.getId()==null){
                        return true;
                    }*/
//                    System.out.println("匹配成功,使用过滤器"+ BankStreamTemplateAdapter.getClass().getSimpleName()+"文件名字"+treasureFile.getSheetName());
//                    //补全字段
//                    infoList.forEach(item -> {
//                        item.setSourceId(treasureFile.getId());
//                        item.setCaseId(treasureFile.getCaseId());
//                        item.setStatementAttributes(treasureRuleFilterService.getStatementAttributes(item, attributeRuleList));
//                    });
                    return false;
                }
            } catch (Exception e) {
//                System.out.println("执行过滤器出错: " + BankStreamTemplateAdapter.getClass().getSimpleName());
                log.error("执行过滤器出错: {}", BankStreamTemplateAdapter.getClass().getSimpleName(), e);
            }
        }
//        System.out.println("未找到匹配的过滤器规则，文件ID: " + treasureFile.getId());
        log.warn("未找到匹配的过滤器规则，文件ID: {}", treasureFile.getId());
        return true;
    }

    /**
     * 获取 StatementAttributes 规则列表（可缓存）
     *
     * @return 规则列表
     */
    private List<TreasureRuleFilterEntity> getAttributeRuleList() {
        return treasureRuleFilterService.list(Wrappers.<TreasureRuleFilterEntity>lambdaQuery()
                .eq(TreasureRuleFilterEntity::getFilterType, TreasureFilterTypeEnum.STATEMENT_ATTRIBUTES.getCode()));
    }

}
