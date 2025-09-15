package cn.szhg.tduck.adapter.bankStream;

import cn.szhg.tduck.adapter.ExcelTemplateAdapter;
import cn.szhg.tduck.treasure.dto.ExcelHeadDto;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Component
public abstract class BankStreamTemplateAdapter implements ExcelTemplateAdapter {

    @Resource
    private TreasureRuleTransformService treasureRuleTransformService;




    public List<TreasureRuleTransformEntity> queryRules(String  name) throws IOException {
        // 获取匹配的规则列表
        return treasureRuleTransformService.list().stream()
                .filter(item -> item.getName().contains(name))
                .toList();
    }

    /**
     * 获取匹配的规则配置
     */
    public TreasureRuleTransformEntity getMatchedRule(ExcelHeadDto excelHeadDto,String modelName) {
        return treasureRuleTransformService.list().stream()
                .filter(item -> item.getName().contains(modelName) &&
                        item.getName().equals(excelHeadDto.getRuleName()))
                .findFirst()
                .orElse(null);
    }


    public Map<String, List<Integer>> getDictReflectMap(String modelName,ExcelHeadDto excelHeadDto){
        // 2. 获取匹配的规则配置
        TreasureRuleTransformEntity matchedRule = getMatchedRule(excelHeadDto,modelName);
        if (matchedRule == null) {
            return null;
        }

        // 3. 构建列映射关系
        Map<String, String> ruleMap = matchedRule.getRuleDict();
        return TransactionExcelUtils.getDictReflectMap(
                ruleMap,
                excelHeadDto.getExcelHeadMap()
        );
    }



}
