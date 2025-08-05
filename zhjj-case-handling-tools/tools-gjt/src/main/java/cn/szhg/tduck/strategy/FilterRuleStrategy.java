package cn.szhg.tduck.strategy;

import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.treasure.constants.enums.QueryMethodEnum;
import cn.szhg.tduck.treasure.constants.enums.filter.TreasureFilterTypeEnum;
import cn.szhg.tduck.treasure.constants.rule.QueryConstants;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleFilterEntity;

import java.util.List;
import java.util.Optional;

public class FilterRuleStrategy {


    /**
     * @param whereBuffer where语句子
     * @param equalsEnabled 是否相同
     * @param ruleList 规则集合
     * @param logic 连接符
     * @param filterType 过滤类型
     */
    public static void buildRuleFilterGroupId(StringBuilder whereBuffer,
                                       Boolean equalsEnabled,
                                       List<TreasureRuleFilterEntity> ruleList,
                                       String logic,
                                       String filterType) {

        if (ruleList == null || ruleList.isEmpty()) return;
        logic = Optional.ofNullable(logic).map(s -> " " + s + " ").orElse(QueryConstants.AND_STR_APPEND);
        boolean isFrist = true;
        // 添加组之间的逻辑（⚠️注意：这里只能是一种完全相同的组，因为无法区分组之间无法保证排序）
        if (!whereBuffer.isEmpty()){
            // 第一个组不加逻辑
            whereBuffer.append(logic);
        }
        whereBuffer.append("( ");
        for (TreasureRuleFilterEntity rule : ruleList) {
            if (!isFrist) whereBuffer.append(logic);
            isFrist = false;

            String field = rule.getTableName() + "." + StrUtil.toUnderlineCase(rule.getTableFieldName());
            String[] values = Optional.ofNullable(rule.getVal()).map(v -> v.split(",")).orElse(new String[0]);
            String symbol = rule.getSymbol();

            boolean useLike = QueryMethodEnum.getMethodByCode(symbol) == QueryMethodEnum.EQ;
            String operator = equalsEnabled ? (useLike ? "LIKE" : "=") : (useLike ? "NOT LIKE" : "<>");

            if (values.length == 0) continue;

            if (values.length == 1) {
                String trim = values[0].trim();
                if(operator.contains("LIKE")){
                    trim = "%" + trim + "%";
                }
                whereBuffer.append(StrUtil.format("{} {} '{}'", field, operator, trim));
            } else {
                whereBuffer.append("( ");
                for (int i = 0; i < values.length; i++) {
                    if (i > 0) whereBuffer.append(equalsEnabled ? QueryConstants.OR_STR_APPEND : QueryConstants.AND_STR_APPEND);
                    String trim = values[i].trim();
                    if(operator.contains("LIKE")){
                        trim = "%" + trim + "%";
                    }
                    whereBuffer.append(StrUtil.format("{} {} '{}'", field, operator, trim));
                }
                whereBuffer.append(" )");
            }
        }

//        if(TreasureFilterTypeEnum.SHIELD.getCode().equals(filterType)){
//            // 全局过滤规则添加账号长度过滤语句
//            whereBuffer.append("AND trading_counterparty_count IS NOT NULL\n" +
//                    "  AND LENGTH(TRIM(trading_counterparty_count)) NOT IN (9, 10)");
//        }
        whereBuffer.append(" )");
    }
}
