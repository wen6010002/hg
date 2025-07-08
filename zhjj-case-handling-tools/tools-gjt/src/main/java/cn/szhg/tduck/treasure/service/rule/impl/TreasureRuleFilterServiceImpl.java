package cn.szhg.tduck.treasure.service.rule.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.treasure.constants.QueryConstants;
import cn.szhg.tduck.treasure.constants.TreasureConstants;
import cn.szhg.tduck.treasure.constants.enums.QueryMethodEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFilterTypeEnum;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleFilterEntity;
import cn.szhg.tduck.treasure.entity.TreasureRuleGroupEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.mapper.TreasureRuleFilterMapper;
import cn.szhg.tduck.treasure.mapper.TreasureRuleGroupMapper;
import cn.szhg.tduck.treasure.service.rule.TreasureRuleFilterService;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * 关纪通-过滤规则管理Service业务层处理
 *
 * @author tduck
 * @date 2024-03-29 14:25:52
 */
@Slf4j
@Service
public class TreasureRuleFilterServiceImpl extends ServiceImpl<TreasureRuleFilterMapper, TreasureRuleFilterEntity> implements TreasureRuleFilterService {



    @Resource
    private TreasureRuleFilterMapper treasureRuleFilterMapper;

    @Resource
    private TreasureRuleGroupMapper treasureRuleGroupMapper;






    /**
     * 通过用户id获取该用户的符合filterType过滤类型规则的专案列表*
     *
     * @param userId     用户id
     * @param filterType 过滤类型
     * @return 列表
     */
    @Override
    public List<TreasureRuleFilterEntity> selectCaseListByUserId(String userId, String filterType) {
        return baseMapper.selectCaseListByUserId(userId, filterType);
    }

    /**
     * 根据专案id获取 规则wrapper
     *
     * @param caseId     专案id
     * @param remarks    备注
     * @param filterType 过滤类型
     * @param enabled    是否开启。是否开启,true为 等于，模糊等于；false为不等于,模糊不匹配
     * @return 规则wrapper
     */
    @Override
    public String getFilterWrapper(String caseId, String remarks, TreasureFilterTypeEnum filterType, boolean enabled) {
        StringBuffer shieldBufferParams = new StringBuffer();
        buildRuleFilterQueryStatement(caseId, remarks, filterType.getCode(), shieldBufferParams, enabled);
        return shieldBufferParams.toString();
    }

    /**
     * 根据专案id获取 规则wrapper
     *
     * @param caseId     专案id
     * @param remarks    备注
     * @param filterType 过滤类型
     * @param enabled    是否开启。是否开启,true为 等于，模糊等于；false为不等于,模糊不匹配
     * @return 规则wrapper
     */
    @Override
    public String getFilterWrapper(String caseId, String remarks, String filterType, boolean enabled) {
        StringBuffer shieldBufferParams = new StringBuffer();
        buildRuleFilterQueryStatement(caseId, remarks, filterType, shieldBufferParams, enabled);
        return shieldBufferParams.toString();
    }

    /**
     * 根据专案id获取 规则wrapper
     *
     * @param caseId     专案id
     * @param filterType 过滤类型
     * @param enabled    是否开启。是否开启,true为 等于，模糊等于；false为不等于,模糊不匹配
     * @return 规则wrapper
     */
    @Override
    public String getFilterWrapper(String caseId, TreasureFilterTypeEnum filterType, boolean enabled) {
        return getFilterWrapper(caseId, null, filterType.getCode(), enabled);
    }

    /**
     * 根据专案id获取 规则wrapper
     * @param caseId
     * @param filterTypeEnum
     * @param enabled
     * @param name 根据name获取指定的组名称
     * @return
     */

    @Override
    public String getFilterWrapper(String caseId, TreasureFilterTypeEnum filterTypeEnum, boolean enabled, String name) {
        StringBuffer shieldBufferParams = new StringBuffer();
        buildRuleFilterQueryStatement( null, filterTypeEnum.getCode(), shieldBufferParams, enabled,name);
        return shieldBufferParams.toString();
    }



    /**
     * 构造规则语句
     *
     * @param caseId        专案id 现在不需要caseId进行查询，构建成公共库
     * @param remarks       备注
     * @param filterType    过滤类型
     * @param financeBuffer 现金语句字符串
     * @param enabled       是否开启,true为 等于，模糊等于；false为不等于,模糊不匹配
     */
    @Override
    public void buildRuleFilterQueryStatement(String caseId, String remarks, String filterType,
                                              StringBuffer financeBuffer, Boolean enabled) {
        this.buildRuleFilterQueryStatement( remarks, filterType, financeBuffer, enabled, null);
    }
    /**
     * 构造规则语句
     *
     * @param remarks       备注
     * @param filterType    过滤类型
     * @param financeBuffer 现金语句字符串
     * @param enabled       是否开启,true为等于，模糊等于；false为不等于,模糊不匹配
     * @param name          增加对规则组名（groupName）的匹配筛选
     */
    @Override
    public void buildRuleFilterQueryStatement( String remarks, String filterType,
                                              StringBuffer financeBuffer, Boolean enabled, String name) {

        if (financeBuffer == null) {
            throw new IllegalArgumentException("financeBuffer cannot be null");
        }

        List<TreasureRuleGroupEntity> ruleGroupEntityList = treasureRuleGroupMapper.selectList(
                Wrappers.<TreasureRuleGroupEntity>lambdaQuery()
                        .eq(ObjectUtil.isNotNull(filterType), TreasureRuleGroupEntity::getFilterType, filterType)
                        .like(ObjectUtil.isNotNull(remarks), TreasureRuleGroupEntity::getRemarks, remarks));

        if (CollUtil.isEmpty(ruleGroupEntityList)) {
            return;
        }

        StringBuilder whereBuffer = new StringBuilder();
        boolean useNameFilter = !ObjectUtil.isEmpty(name);
        String[] names = useNameFilter ? name.split(";") : null;
        // 遍历规则组
        for (TreasureRuleGroupEntity group : ruleGroupEntityList) {
            if (!useNameFilter || Arrays.asList(names).contains(group.getGroupName())) {
                List<TreasureRuleFilterEntity> groupRuleList = treasureRuleFilterMapper.selectList(
                        Wrappers.<TreasureRuleFilterEntity>lambdaQuery()
                                .eq(TreasureRuleFilterEntity::getGroupId, group.getId()));
                String logic = group.getLogic();
                buildRuleFilterGroupId(whereBuffer, enabled, groupRuleList, logic,filterType);
                //System.out.println("whereBuffer = " + whereBuffer);
            }
        }
        financeBuffer.append(QueryConstants.AND_STR_APPEND)
                    .append("( ")
                    .append(whereBuffer)
                    .append(" )");
    }


    public void buildRuleFilterGroupId(StringBuilder whereBuffer,
                                       Boolean enabled,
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
            String operator = enabled ? (useLike ? "LIKE" : "=") : (useLike ? "NOT LIKE" : "<>");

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
                    if (i > 0) whereBuffer.append(enabled ? QueryConstants.OR_STR_APPEND : QueryConstants.AND_STR_APPEND);
                    String trim = values[i].trim();
                    if(operator.contains("LIKE")){
                        trim = "%" + trim + "%";
                    }
                    whereBuffer.append(StrUtil.format("{} {} '{}'", field, operator, trim));
                }
                whereBuffer.append(" )");
            }
        }

        if(TreasureFilterTypeEnum.SHIELD.getCode().equals(filterType)){
            // 全局过滤规则添加账号长度过滤语句
            whereBuffer.append("AND trading_counterparty_count IS NOT NULL\n" +
                    "  AND LENGTH(TRIM(trading_counterparty_count)) NOT IN (9, 10)");
        }
        whereBuffer.append(" )");
    }

    /**
     * 构造规则语句 对列表进行处理。
     * @param whereBuffer
     * @param enabled
     * @param ruleList
     * @param logic
     */
    public void buildRuleFilterGroupId2(StringBuilder whereBuffer,
                                       Boolean enabled,
                                       List<TreasureRuleFilterEntity> ruleList,
                                       String logic,String filterType){
        boolean isFirstCondition = true;

        //获取rule 的logic
        if (ObjectUtil.isNotNull(logic)){
            logic=" "+logic+" ";
        }else{
            logic = QueryConstants.AND_STR_APPEND;
        }

        for (TreasureRuleFilterEntity rule : ruleList) {
            String ruleLogic=QueryConstants.OR_STR_APPEND;
            if(ObjectUtil.isNotNull(ruleList)&&ObjectUtil.isNotNull(ruleList.getFirst().getLogic())){
                ruleLogic=" "+rule.getLogic()+" ";
            }
            String tableName = rule.getTableName();
            String field = tableName + "." + StrUtil.toUnderlineCase(rule.getTableFieldName());
            String values = rule.getVal();
            if (ObjectUtil.isNull(values)) {
                values = "";
            }
            String[] valSplit = values.split(",");
            String  val;
            String symbol = rule.getSymbol();
            //    是，模糊等于| 不，不等于,模糊不匹配
            if (QueryMethodEnum.getMethodByCode(symbol) == QueryMethodEnum.EQ) {
                if (enabled) {
                    if (isFirstCondition) {
                        whereBuffer.append(QueryConstants.OR_STR_APPEND).append("( ");
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} LIKE '%{}%'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} LIKE '%{}%'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(ruleLogic).append(StrUtil.format("{} LIKE '%{}%'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }
                    else {
                        whereBuffer.append(logic);
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} LIKE '%{}%'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} LIKE '%{}%'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(ruleLogic).append(StrUtil.format("{} LIKE '%{}%'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }

                } else {
                    if (isFirstCondition) {
                        whereBuffer.append(QueryConstants.OR_STR_APPEND).append("( ");
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} NOT LIKE '%{}%'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} NOT LIKE '%{}%'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(ruleLogic).append(StrUtil.format("{} NOT LIKE '%{}%'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }
                    else {
                        whereBuffer.append(logic);
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} NOT LIKE '%{}%'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} NOT LIKE '%{}%'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(ruleLogic).append(StrUtil.format("{} NOT LIKE '%{}%'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }
                }
            } else {    //         是， 完全等于| 不，完全不等于
                if (enabled) {
                    if (isFirstCondition) {
                        whereBuffer.append(QueryConstants.OR_STR_APPEND).append("( ");
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} = '{}'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} = '{}'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(ruleLogic).append(StrUtil.format("{} = '{}'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }
                    else {
                        whereBuffer.append(logic);
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} = '{}'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} = '{}'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(ruleLogic).append(StrUtil.format("{} = '{}'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }
                } else {
                    if (isFirstCondition) {
                        whereBuffer.append(QueryConstants.OR_STR_APPEND).append("( ");
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} <> '{}'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} <> '{}'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(ruleLogic).append(StrUtil.format("{} <> '{}'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }
                    else {
                        whereBuffer.append(logic);
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} <> '{}'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} <> '{}'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(ruleLogic).append(StrUtil.format("{} <> '{}'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }
                }
            }
            isFirstCondition=false;

        }


        whereBuffer.append(" )");
    }

    /**
     * 构造规则语句 对列表进行处理。
     * @param whereBuffer
     * @param enabled
     * @param ruleList
     */
    public void buildRuleFilterGroupId(StringBuilder whereBuffer, Boolean enabled, List<TreasureRuleFilterEntity> ruleList){
        boolean isFirstCondition = true;
        for (TreasureRuleFilterEntity rule : ruleList) {
            String tableName = rule.getTableName();
            String field = tableName + "." + StrUtil.toUnderlineCase(rule.getTableFieldName());
            String values = rule.getVal();
            if (ObjectUtil.isNull(values)) {
                values = "";
            }
            String[] valSplit = values.split(",");
            String  val;
            String symbol = rule.getSymbol();
            //    是，模糊等于| 不，不等于,模糊不匹配
            if (QueryMethodEnum.getMethodByCode(symbol) == QueryMethodEnum.EQ) {
                if (enabled) {
                    if (isFirstCondition) {
                        whereBuffer.append(QueryConstants.OR_STR_APPEND).append("( ");
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} LIKE '%{}%'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} LIKE '%{}%'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(QueryConstants.OR_STR_APPEND).append(StrUtil.format("{} LIKE '%{}%'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }
                    else {
                        whereBuffer.append(QueryConstants.AND_STR_APPEND);
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} LIKE '%{}%'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} LIKE '%{}%'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(QueryConstants.OR_STR_APPEND).append(StrUtil.format("{} LIKE '%{}%'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }

                } else {
                    if (isFirstCondition) {
                        whereBuffer.append(QueryConstants.OR_STR_APPEND).append("( ");
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} NOT LIKE '%{}%'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} NOT LIKE '%{}%'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(QueryConstants.OR_STR_APPEND).append(StrUtil.format("{} NOT LIKE '%{}%'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }
                    else {
                        whereBuffer.append(QueryConstants.AND_STR_APPEND);
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} NOT LIKE '%{}%'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} NOT LIKE '%{}%'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(QueryConstants.OR_STR_APPEND).append(StrUtil.format("{} NOT LIKE '%{}%'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }
                }
            } else {    //         是， 完全等于| 不，完全不等于
                if (enabled) {
                    if (isFirstCondition) {
                        whereBuffer.append(QueryConstants.OR_STR_APPEND).append("( ");
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} = '{}'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} = '{}'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(QueryConstants.OR_STR_APPEND).append(StrUtil.format("{} = '{}'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }
                    else {
                        whereBuffer.append(QueryConstants.AND_STR_APPEND);
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} = '{}'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} = '{}'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(QueryConstants.OR_STR_APPEND).append(StrUtil.format("{} = '{}'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }
                } else {
                    if (isFirstCondition) {
                        whereBuffer.append(QueryConstants.OR_STR_APPEND).append("( ");
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} <> '{}'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} <> '{}'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(QueryConstants.OR_STR_APPEND).append(StrUtil.format("{} <> '{}'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }
                    else {
                        whereBuffer.append(QueryConstants.AND_STR_APPEND);
                        if (valSplit.length == 1) {
                            whereBuffer.append(StrUtil.format("{} <> '{}'", field, valSplit[0].trim()));
                        } else {
                            whereBuffer.append("( ").append(StrUtil.format("{} <> '{}'", field, valSplit[0].trim()));
                            for (int i = 1; i < valSplit.length; i++) {
                                val = valSplit[i].trim();
                                whereBuffer.append(QueryConstants.OR_STR_APPEND).append(StrUtil.format("{} <> '{}'", field, val));
                            }
                            whereBuffer.append(" ) ");
                        }
                    }
                }
            }
            isFirstCondition=false;

        }
        whereBuffer.append(" )");
    }

    /**
     * 获取流水属性*
     *
     * @param info     流水数据
     * @param ruleList 规则列表
     * @return 流水属性
     */
    @Override
    public String getStatementAttributes(TreasureTransactionEntity info, List<TreasureRuleFilterEntity> ruleList) {
        for (TreasureRuleFilterEntity rule : ruleList) {
//            交易对方名称
            if (ObjectUtil.equals(rule.getTableFieldName(), TreasureConstants.STATEMENT_ATTRIBUTE_TRADING_COUNTERPARTY_NAME)
                    && info.getTradingCounterpartyName().contains(rule.getVal())) {
                return getStatementAttributes(info, rule);
            }
//            备注
            if (ObjectUtil.equals(rule.getTableFieldName(), TreasureConstants.STATEMENT_ATTRIBUTE_REMARKS)
                    && info.getRemarks().contains(rule.getVal())) {
                return getStatementAttributes(info, rule);
            }
        }
        return TreasureConstants.DEFAULT_STATEMENT_ATTRIBUTE;
    }



    /**
     * 获取流水属性
     *
     * @param info 流水
     * @param rule 规则
     * @return 流水属性
     */
    private String getStatementAttributes(TreasureTransactionEntity info, TreasureRuleFilterEntity rule) {
        //                若为 【个人转账|公司转账】规则 需要额外判断
        if (ObjectUtil.equals(rule.getRemarks(), TreasureConstants.STATEMENT_ATTRIBUTE_TRANSFER)) {
//                交易对方名称 包含【公司】或者 长度大于5 视为【公司转账】，否则视为【个人转账】
            if (info.getTradingCounterpartyName().contains(TreasureConstants.STATEMENT_ATTRIBUTE_COMPANY)
                    || info.getTradingCounterpartyName().length() >= TreasureConstants.STATEMENT_ATTRIBUTE_COMPANY_LENGTH) {
                return TreasureConstants.STATEMENT_ATTRIBUTE_TRANSFER_COMPANY;
            } else {
                return TreasureConstants.STATEMENT_ATTRIBUTE_TRANSFER_PERSONAL;
            }
        } else {
            return rule.getRemarks();
        }
    }






    @Override
    public Page myPage(Page page, TreasureRuleFilterEntity entity) {
        return baseMapper.myPage(page,entity);
    }

    @Override
    public void deleteByIds(List<String> filterListIds) {
        treasureRuleFilterMapper.deleteByIds(filterListIds);
    }


}
