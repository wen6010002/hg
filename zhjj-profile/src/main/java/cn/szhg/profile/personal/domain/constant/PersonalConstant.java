package cn.szhg.profile.personal.domain.constant;

/**
 * 数字画像-常量类
 */
public final class PersonalConstant {
    /**
     * 查询特定关员特定关系数量的CQL模板
     * 参数1: 关系类型
     * 参数2: 关号
     * 参数3: 关号(用于排除自身)
     */
    public static final String RELATION_COUNT_QUERY_TEMPLATE =
            "MATCH (p1:`关员`)-[r:%s]->(p2:`关员`) " +
                    "WHERE p1.关号 = %s AND p2.关号 <> %s " +
                    "RETURN COUNT(DISTINCT p2) AS count";

}
