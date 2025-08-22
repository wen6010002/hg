package cn.szhg.profile.personal.domain.constant;

import java.util.Arrays;
import java.util.List;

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

    /**
     * 已办理 函文件公开
     */
    public static final String STATUS_FINISH = "5";


    public static final List<String> LIST_PARTY_LIST = Arrays.asList("警告", "记过", "记大过", "降级", "撤职", "开除");
    public static final List<String> TATLE_INFO_LIST = Arrays.asList("党内警告", "严重警告", "撤销党内职务", "留党察看", "开除党籍");

}
