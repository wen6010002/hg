package cn.szhg.smartbrain.modeling.entity.utils;

import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.FreightInspectionVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseLocalVo;
import cn.szhg.api.customsbusiness.vo.search.SearchTrajectoryDetailVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelResponseDetailVo;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
/**
 * 散点定位方法
 * */
public class AssignValuesBasedOnTimeUtils {

    /**
     * 查验集中度，查验改派集中度
     * 根据时间从大到小为 list 的 value 字段赋值，范围为 0.20 到 0.85。
     *
     * @param checkDetailResponseVoList 输入的列表
     * @return 赋值后的列表
     */
    public static List<CheckDetailResponseVo> assignValuesBasedOnTime(List<CheckDetailResponseVo> checkDetailResponseVoList) {
        // 按照 time 字段从大到小排序
        List<CheckDetailResponseVo> sortedList = checkDetailResponseVoList.stream()
                .sorted(Comparator.comparing(FreightInspectionVo::getScatterTime, Comparator.reverseOrder()))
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

    /**
     * 邮件查验集中度
     * 根据时间从大到小为 list 的 value 字段赋值，范围为 0.20 到 0.85。
     *
     * @param mailDetailResponseLocalVoList 输入的列表
     * @return 赋值后的列表
     */
    public static List<MailDetailResponseLocalVo> assignValuesBasedOnTimeMail(List<MailDetailResponseLocalVo> mailDetailResponseLocalVoList) {
        // 按照 time 字段从大到小排序
        List<MailDetailResponseLocalVo> sortedList = mailDetailResponseLocalVoList.stream()
                .sorted(Comparator.comparing(FreightInspectionVo::getScatterTime, Comparator.reverseOrder()))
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

    /**
     * 跨境电商查验集中度
     * 根据时间从大到小为 list 的 value 字段赋值，范围为 0.20 到 0.85。
     *
     * @param crossFocusDetailResponseVoList 输入的列表
     * @return 赋值后的列表
     */
    public static List<CrossFocusDetailResponseVo> assignValuesBasedOnTimeCross(List<CrossFocusDetailResponseVo> crossFocusDetailResponseVoList) {
        // 按照 time 字段从大到小排序
        List<CrossFocusDetailResponseVo> sortedList = crossFocusDetailResponseVoList.stream()
                .sorted(Comparator.comparing(FreightInspectionVo::getScatterTime, Comparator.reverseOrder()))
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


    /**
     * 车道跟科、车道集中
     * 根据时间从大到小为 list 的 value 字段赋值，范围为 0.20 到 0.85。
     *
     * @param travelResponseDetailVos 输入的列表
     * @return 赋值后的列表
     */
    public static List<TravelResponseDetailVo> assignValuesBasedOnTimeTravel(List<TravelResponseDetailVo> travelResponseDetailVos) {
        // 按照 time 字段从大到小排序
        List<TravelResponseDetailVo> sortedList = travelResponseDetailVos.stream()
                .sorted(Comparator.comparing(FreightInspectionVo::getScatterTime, Comparator.reverseOrder()))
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


    /**
     * 旅检大厅
     * 根据时间从大到小为 list 的 value 字段赋值，范围为 0.20 到 0.85。
     *
     * @param travelResponseDetailVos 输入的列表
     * @return 赋值后的列表
     */
    public static List<SearchTrajectoryDetailVo> assignValuesBasedOnTimeHall(List<SearchTrajectoryDetailVo> travelResponseDetailVos) {
        // 按照 time 字段从大到小排序
        List<SearchTrajectoryDetailVo> sortedList = travelResponseDetailVos.stream()
                .sorted(Comparator.comparing(FreightInspectionVo::getScatterTime, Comparator.reverseOrder()))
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
