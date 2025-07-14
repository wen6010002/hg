package cn.szhg.tduck.treasure.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;

import cn.szhg.tduck.treasure.constants.QueryConstants;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.constants.enums.QueryConditionTypeEnum;
import cn.szhg.tduck.treasure.constants.enums.QueryMethodEnum;
import cn.szhg.tduck.treasure.vo.QueryConditionGroupVO;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;
import java.util.stream.Collectors;

/**
 * QueryConditionUtils 查询条件工具类
 *
 * @author WuChaoRun
 * @createTime 2023/12/4 16:17:27
 */
@Component
public class QueryConditionUtils {

    /**
     * 构造条件查询语句 *
     *
     * @param tableName         表名
     * @param fields            表字段对应map
     * @param conditionGroup    条件组合参数
     * @param whereBufferParams 构造的字符串
     */
    public void buildQueryStatement(String tableName, Map<String, Object> fields, QueryConditionGroupVO conditionGroup, StringBuffer whereBufferParams) {
        // 创建查询条件对象
        StringBuffer whereBuffer = new StringBuffer();
        buildQueryStatement(tableName, fields, conditionGroup, conditionGroup.getLogic(), whereBuffer);
        whereBufferParams.append(whereBuffer);
        int startIndex = whereBufferParams.indexOf("(");
        if (startIndex > -1) {
            whereBufferParams.delete(0, startIndex);
        }
    }

    /**
     * 构造条件查询语句 *
     *
     * @param tableName         表名
     * @param fields            表字段对应map
     * @param conditionGroup    条件组合参数
     * @param parentLogic             逻辑运算符
     * @param whereBuffer 构造的字符串
     */
    private boolean buildQueryStatement(String tableName,
                                        Map<String, Object> fields,
                                        QueryConditionGroupVO conditionGroup,
                                        String parentLogic,
                                        StringBuffer whereBuffer) {

        if (conditionGroup == null) {
            return false;
        }

        boolean hasCondition = false;
        StringBuilder currentBuffer = new StringBuilder();

        if (QueryConditionTypeEnum.CONDITION.getLabel().equals(conditionGroup.getType())) {
            String field = conditionGroup.getField();
            String tableField = StrUtil.toUnderlineCase(field);
            Object fieldType = fields.getOrDefault(field, null);

            StringBuffer temp = new StringBuffer();
            boolean built = buildBaseQueryStatement(tableName, tableField, fieldType, conditionGroup.getSymbol(), conditionGroup.getValue(), temp);

            if (built) {
                currentBuffer.append(temp);
                hasCondition = true;
            }

        } else if (QueryConditionTypeEnum.GROUP.getLabel().equals(conditionGroup.getType())) {
            List<QueryConditionGroupVO> conditions = conditionGroup.getConditionList();
            if (CollUtil.isEmpty(conditions)) {
                return false;
            }

            String groupLogic = conditionGroup.getLogic();
            boolean first = true;

            for (QueryConditionGroupVO sub : conditions) {
                StringBuffer subBuffer = new StringBuffer();
                boolean result = buildQueryStatement(tableName, fields, sub, groupLogic, subBuffer);

                if (result) {
                    if (!first) {
                        currentBuffer.append(" ").append(groupLogic).append(" ");
                    }
                    currentBuffer.append(subBuffer);
                    hasCondition = true;
                    first = false;
                }
            }

            if (hasCondition) {
                currentBuffer.insert(0, "(").append(")");
            }
        }

        if (hasCondition && !whereBuffer.isEmpty()) {
            whereBuffer.append(" ").append(parentLogic).append(" ");
        }

        if (hasCondition) {
            whereBuffer.append(currentBuffer);
        }

        return hasCondition;
    }

    /**
     * 构造基础的条件查询语句 *
     *
     * @param tableName   表名
     * @param field       字段
     * @param fieldType   字段类型
     * @param symbol      符号
     * @param value       值
     * @param whereBuffer 构造的字符串
     */
    private Boolean buildBaseQueryStatement(String tableName, String field, Object fieldType, String symbol, Object value, StringBuffer whereBuffer) {
        if (ObjectUtil.isNull(fieldType)) {
            return  Boolean.FALSE;
        }
        field = tableName + "." + field;
        //                        运算符转化
        switch (QueryMethodEnum.getMethodByCode(symbol)) {
            //完全等于
            case FULL_EQ:
                whereBuffer.append(StrUtil.format("{} = '{}'", field, value));
                break;
            //完全不等于
            case FULL_NE:
                whereBuffer.append(StrUtil.format("{} <>  '{}'", field, value));
                break;
                //等于。如果值非空 进行默认查询方式 string 为模糊匹配 数值为完全相等
            case EQ:
                if (ObjectUtil.equals(fieldType, String.class)) {
                    whereBuffer.append(StrUtil.format("{} LIKE '%{}%'", field, value));
                } else if (isNumberByFieldType(fieldType)) {
                    whereBuffer.append(StrUtil.format("{} = '{}'", field, value));
                } else {
                    whereBuffer.append(StrUtil.format("{} = '{}'", field, value));
                }
                break;
            //不等于。如果值非空 进行默认查询方式 string 为模糊匹配 数值为完全相等
            case NE:
                if (ObjectUtil.equals(fieldType, String.class)) {
                    whereBuffer.append(StrUtil.format("{} NOT LIKE '%{}%'", field, value));
                } else if (isNumberByFieldType(fieldType)) {
                    whereBuffer.append(StrUtil.format("{} <>  '{}'", field, value));
                } else {
                    whereBuffer.append(StrUtil.format("{} <>  '{}'", field, value));
                }
                break;
            case INCLUDE:
                buildIncludeQuery(field, value, true, whereBuffer);
                break;
            case NOT_INCLUDE:
                buildIncludeQuery(field, value, false, whereBuffer);
                break;
            case IS_NULL:
                buildIsNullQuery(field, true, whereBuffer);
                break;
            case NOT_NULL:
                buildIsNullQuery(field, false, whereBuffer);
                break;
            case GT:
                whereBuffer.append(StrUtil.format("{} > {}", field, getTypeValue(value)));
                break;
            case GE:
                whereBuffer.append(StrUtil.format("{} >= {}", field, getTypeValue(value)));
                break;
            case LT:
                whereBuffer.append(StrUtil.format("{} < {}", field, getTypeValue(value)));
                break;
            case LE:
                whereBuffer.append(StrUtil.format("{} <= {}", field, getTypeValue(value)));
                break;
            case TIME_RANGE:
                Map<String, DateTime> rangDateTime = (Map<String, DateTime>) value;
                if (MapUtil.isNotEmpty(rangDateTime)) {
                    whereBuffer.append(StrUtil.format("({} >= '{}' and {} <= '{}')", field, rangDateTime.get("beginDate"), field, rangDateTime.get("endDate")));
                }
                break;
            default:
                break;
        }
        return Boolean.TRUE;
    }

    /**
     * 根据类获取其属性名称与类型的map *
     *
     * @param searchObj 类
     * @return 属性名称与类型的map
     */
    public Map<String, Object> getFiledListInfo(Object searchObj) {
        Field[] fields = searchObj.getClass().getDeclaredFields();
        Map<String, Object> infoMap = new HashMap<>(16);
        for (Field field : fields) {
            infoMap.put(field.getName(), field.getType());
        }
        return infoMap;
    }

    /**
     * 构造 IS NULL / IS NOT NULL 查询语句，支持 JSON 字段处理
     *
     * @param field       字段名
     * @param is          是否为 NULL（true: IS NULL, false: IS NOT NULL）
     * @param whereBuffer 拼接结果
     */
    private void buildIsNullQuery(String field, boolean is, StringBuffer whereBuffer) {
        if (StrUtil.isBlank(field)) {
            return;
        }
        if (isJsonField(field)) {
            whereBuffer.append(StrUtil.format("JSON_TYPE({}) {} 'NULL'", field, is ? "=" : "<>"));
        } else {
            whereBuffer.append(StrUtil.format("{} IS {}", field, is ? "NULL" : "NOT NULL"));
        }
    }

    /**
     * 是否是json对象的字段
     *
     * @param field 字段
     * @return 是否是json对象的字段
     */
    private Boolean isJsonField(String field) {
        return (StrUtil.isNotBlank(field) && field.matches(".*\\d+.*"));
    }





    /**
     * 构造 IN / NOT IN 查询条件
     *
     * @param field       字段名
     * @param value       值（支持 List 或 逗号分隔字符串）
     * @param is          true: IN, false: NOT IN
     * @param whereBuffer 拼接结果
     */
    private void buildIncludeQuery(String field, Object value, boolean is, StringBuffer whereBuffer) {
        List<String> list = new ArrayList<>();

        if (value == null) {
            return; // 空值不参与条件
        }

        if (value instanceof Collection<?>) {
            list = ((Collection<?>) value).stream()
                    .map(Object::toString)
                    .map(s -> "'" + s.replace("'", "''") + "'")
                    .collect(Collectors.toList());
        } else if (value instanceof String) {
            String[] values = ((String) value).split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR);
            for (String tmp : values) {
                String trimmed = tmp.trim();
                if (trimmed.isEmpty()) continue;
                list.add("'" + trimmed.replace("'", "''") + "'");
            }
        } else {
            // 其他类型尝试转成字符串
            list.add("'" + value.toString().replace("'", "''") + "'");
        }

        if (!list.isEmpty()) {
            String operator = is ? "IN" : "NOT IN";
            String joinedValues = String.join(",", list);
            whereBuffer.append(StrUtil.format("{} {} ({})", field, operator, joinedValues));
        }
    }

    /**
     * 获取类型数值 *
     *
     * @param value 数值
     * @return 数值
     */
    private Object getTypeValue(Object value) {
        if (ObjectUtil.isNull(value)) {
            return value;
        }
        String valStr = value.toString();
        return NumberUtil.isNumber(valStr) ? NumberUtil.parseNumber(valStr) : "'" + valStr + "'";
    }

    /**
     * 判断字段类型是否为数值类型的
     *
     * @param fieldType 字段类型
     * @return 是否为数值类型
     */
    private Boolean isNumberByFieldType(Object fieldType) {
        if (fieldType == null) {
            return Boolean.FALSE;
        }

        // 所有 Java 数值类型（不包括 Boolean）
        return ObjectUtil.equals(fieldType, Byte.class) || ObjectUtil.equals(fieldType, byte.class)
                || ObjectUtil.equals(fieldType, Short.class) || ObjectUtil.equals(fieldType, short.class)
                || ObjectUtil.equals(fieldType, Integer.class) || ObjectUtil.equals(fieldType, int.class)
                || ObjectUtil.equals(fieldType, Long.class) || ObjectUtil.equals(fieldType, long.class)
                || ObjectUtil.equals(fieldType, Float.class) || ObjectUtil.equals(fieldType, float.class)
                || ObjectUtil.equals(fieldType, Double.class) || ObjectUtil.equals(fieldType, double.class)
                || ObjectUtil.equals(fieldType, BigDecimal.class)
                || ObjectUtil.equals(fieldType, BigInteger.class);
    }



    //    /**
//     * 构造include语句 *
//     *
//     * @param field       字段名
//     * @param value       值
//     * @param is          是否为IN, (true:"IN", false:"NOT IN")
//     * @param whereBuffer 查询语句
//     */
//    private void buildIncludeQuery(String field, Object value, boolean is, StringBuffer whereBuffer) {
//        List<String> list = ListUtil.toList();
//        if (value instanceof List) {
//            list = (List<String>) value;
//        } else if (value instanceof String) {
//            String[] valueList = ((String) value).split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR);
//            for (String tmp : valueList) {
//                if (tmp.startsWith("'") && tmp.endsWith("'")) {
//                    list.add(tmp);
//                } else {
//                    list.add("'" + tmp + "'");
//                }
//            }
//        }
//        whereBuffer.append(StrUtil.format("{} {} ({})", field, is ? "IN" : "NOT IN", CollUtil.join(list, ",")));
//    }

//    /**
//     * 构造模糊匹配语句 *
//     *
//     * @param field       字段名
//     * @param value       值
//     * @param is          是否为like, (true:"like", false:"NOT like")
//     * @param whereBuffer 查询语句
//     */
//    private void buildLikeMateQuery(String field, Object value, boolean is, StringBuffer whereBuffer) {
//        List<String> list = ListUtil.toList();
//        if (value instanceof List) {
//            list = (List<String>) value;
//        } else if (value instanceof String) {
//            String[] valueList = ((String) value).split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR);
//            for (String tmp : valueList) {
//                if (tmp.startsWith("'") && tmp.endsWith("'")) {
//                    list.add(tmp);
//                } else {
//                    list.add("'" + tmp + "'");
//                }
//            }
//        }
//        if (!list.isEmpty()) {
//
//
//            whereBuffer.append(StrUtil.format("{} {} ({})", field, is ? "IN" : "NOT IN", CollUtil.join(list, ",")));
//        }
//    }

    //    /**
//     * 构造isNull语句 *
//     *
//     * @param field       字段名
//     * @param is          是否为Null, (true:"Null", false:"NOT Null")
//     * @param whereBuffer 查询语句
//     */
//    private void buildIsNullQuery(String field, boolean is, StringBuffer whereBuffer) {
//        if (isJsonField(field)) {
//            whereBuffer.append(StrUtil.format("JSON_TYPE({}) {} 'NULL'", field, is ? "=" : "<>"));
//        } else {
//            whereBuffer.append(StrUtil.format("{} IS  {}", field, is ? "NULL" : "NOT NULL"));
//        }
//    }

    //
//    private Boolean buildQueryStatement2(String tableName, Map<String, Object> fields, QueryConditionGroupVO conditionGroup, String logic, StringBuffer whereBufferParams) {
//        // 创建查询条件对象
//        StringBuffer whereBuffer = new StringBuffer();
//        if (ObjectUtil.isNotNull(conditionGroup)) {
////            logic = 'condition'
//            if (StrUtil.equals(conditionGroup.getType(), QueryConditionTypeEnum.CONDITION.getLabel())) {
//                if (StrUtil.isNotBlank(conditionGroup.getField())) {
////                    获取对应字段
//                    String field = conditionGroup.getField();
////                    获取对应字段在数据库表中的字段
//                    String tableField = StrUtil.toUnderlineCase(field);
////                    获取对应字段的数据类型
//                    Object fieldType = fields.getOrDefault(field, null);
//                    buildBaseQueryStatement(tableName, tableField, fieldType, conditionGroup.getSymbol(), conditionGroup.getValue(), whereBuffer);
//                }
////                加逻辑前缀拼接字符串
//                if (StrUtil.isNotBlank(whereBuffer)) {
//                    whereBufferParams.append(logic).append("(").append(whereBuffer).append(")");
//                }
//            }
//            //            logic = 'group'
//            if (StrUtil.equals(conditionGroup.getType(), QueryConditionTypeEnum.GROUP.getLabel())) {
////                遍历分组的条件
//                for (QueryConditionGroupVO cItem : conditionGroup.getConditionList()) {
//                    if (ObjectUtil.isNotNull(cItem.getType())) {
//                        buildQueryStatement(tableName, fields, cItem, conditionGroup.getLogic(), whereBuffer);
//                    }
//                }
////                遍历分组的条件后 规则不为空则加逻辑前缀拼接字符串
//                if (StrUtil.isNotBlank(whereBuffer)) {
//                    if (StrUtil.equalsIgnoreCase(conditionGroup.getLogic(), QueryConstants.AND_STR)) {
//                        whereBufferParams.append(QueryConstants.BLANK_STR).append(logic).append(QueryConstants.BLANK_STR)
//                                .append("(").append(QueryConstants.AND_STR_PRE_APPEND).append(whereBuffer).append(")");
//                    }
//                    if (StrUtil.equalsIgnoreCase(conditionGroup.getLogic(), QueryConstants.OR_STR)) {
//                        whereBufferParams.append(QueryConstants.BLANK_STR).append(logic)
//                                .append("(").append(QueryConstants.OR_STR_PRE_APPEND).append(whereBuffer).append(")");
//                    }
//                }
//            }
//        }
//        return Boolean.TRUE;
//    }



}
