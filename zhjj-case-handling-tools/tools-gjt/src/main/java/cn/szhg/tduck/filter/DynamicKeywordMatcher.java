package cn.szhg.tduck.filter;

import cn.szhg.tduck.treasure.constants.enums.filter.TreasureFilterTypeEnum;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleFilterEntity;
import cn.szhg.tduck.treasure.service.rule.TreasureRuleFilterService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DynamicKeywordMatcher {

    private final TreasureRuleFilterService treasureRuleFilterService;

    private volatile KeywordMatcher matcher = new KeywordMatcher(Collections.emptyList());

    @PostConstruct
    public void init() {
        refresh();
    }

    public void refresh() {
        // 查询关键词逻辑
        LambdaQueryWrapper<TreasureRuleFilterEntity> eq = new LambdaQueryWrapper<TreasureRuleFilterEntity>()
                .eq(TreasureRuleFilterEntity::getTableFieldName, "tradingCounterpartyName")
                .eq(TreasureRuleFilterEntity::getFilterType, TreasureFilterTypeEnum.SHIELD.getCode()).select(TreasureRuleFilterEntity::getVal);
        List<String> list = Arrays.stream(treasureRuleFilterService.getOne(eq).getVal().split(",")).toList();
        this.matcher = new KeywordMatcher(list);
    }

    public boolean containsAnyKeyword(String text) {
        return matcher.containsAnyKeyword(text);
    }
}
