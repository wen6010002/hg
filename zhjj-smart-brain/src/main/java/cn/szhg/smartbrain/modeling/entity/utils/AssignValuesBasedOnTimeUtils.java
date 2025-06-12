package cn.szhg.smartbrain.modeling.entity.utils;

import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class AssignValuesBasedOnTimeUtils {

    /**
     * 根据时间从大到小为 list 的 value 字段赋值，范围为 0.20 到 0.85。
     *
     * @param checkDetailResponseVoList 输入的列表
     * @return 赋值后的列表
     */
    public static List<CheckDetailResponseVo> assignValuesBasedOnTime(List<CheckDetailResponseVo> checkDetailResponseVoList) {
        if (checkDetailResponseVoList == null || checkDetailResponseVoList.isEmpty()) {
            return Collections.emptyList(); // 如果列表为空，直接返回空列表
        }

        // 按照 time 字段从大到小排序
        List<CheckDetailResponseVo> sortedList = checkDetailResponseVoList.stream()
                .sorted(Comparator.comparing(vo -> vo.getScatterTime(), Comparator.reverseOrder()))
                .collect(Collectors.toList());

        // 计算步长
        int size = sortedList.size();
        double step = (size > 1) ? (0.85 - 0.20) / (size - 1) : 0.0;

        // 为 value 赋值
        for (int i = 0; i < size; i++) {
            double value = 0.85 - (i * step);
            sortedList.get(i).setScatterValue(value);
        }

        return sortedList;
    }
}
