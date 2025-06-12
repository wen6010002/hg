package cn.szhg.smartbrain.modeling.entity.utils;


import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 统计通关查验数据
 * 车牌、司机、经营单位、申报单位、货主单位、商品、查验人、查验科长
 * */
public class StatisticsInformationUtils {

    /**
     * 对CheckDetailResponseVo列表进行统计
     * @param checkDetailResponseVoList 要统计的列表
     * @return 统计结果
     */
    public static Map<String, String> countUniqueValues(List<CheckDetailResponseVo> checkDetailResponseVoList) {
        // 创建一个Map来存储统计结果
        Map<String, Map<String, Integer>> countMap = new HashMap<>();

        // 初始化统计字段
        String[] fields = {"veLicense", "driverName", "agentName", "tradeName", "ownerName", "goodsNames","checkPerson","chief"};
        for (String field : fields) {
            countMap.put(field, new HashMap<>());
        }

        // 遍历列表进行统计
        for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
            for (String field : fields) {
                String value = getValue(vo, field);
                if (value != null) {
                    countMap.get(field).merge(value, 1, Integer::sum);
                }
            }
        }

        // 构造最终结果
        Map<String, String> result = new HashMap<>();
        for (String field : fields) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Integer> entry : countMap.get(field).entrySet()) {
                if (sb.length() > 0) sb.append(",");
                sb.append(entry.getKey()).append("(").append(entry.getValue()).append(")");
            }
            result.put(field, sb.toString());
        }

        return result;
    }

    /**
     * 根据字段名从CheckDetailResponseVo对象中获取对应的值
     * @param vo CheckDetailResponseVo对象
     * @param fieldName 字段名
     * @return 字段对应的值
     */
    private static String getValue(CheckDetailResponseVo vo, String fieldName) {
        switch (fieldName) {
            case "veLicense":
                return vo.getVeLicense();
            case "driverName":
                return vo.getDriverName();
            case "agentName":
                return vo.getAgentName();
            case "tradeName":
                return vo.getTradeName();
            case "ownerName":
                return vo.getOwnerName();
            case "goodsNames":
                return vo.getGoodsName();
            case "checkPerson":
                return vo.getMacChkPersonFirst();
            case "chief":
                return vo.getChief();
            default:
                return null;
        }
    }
}
