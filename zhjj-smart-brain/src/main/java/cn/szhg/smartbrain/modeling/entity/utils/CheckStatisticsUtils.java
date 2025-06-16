package cn.szhg.smartbrain.modeling.entity.utils;


import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckStatisticsVo;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 统计查验审批数据
 * 科室、人员、查验次数、查获次数、查获率、全部查验次数、全部查获次数、全部查获率
 * */
public class CheckStatisticsUtils {

    /**
     * 根据查验详情数据分组统计查验次数、查获次数和查获率
     *
     * @param list 查验详情数据列表
     * @return 分组统计结果
     */
    public  static Map<String, CheckStatisticsVo> groupAndCount(List<CheckDetailResponseVo> list) {

        return list.stream()
                .collect(Collectors.groupingBy(
                        vo -> vo.getCmCheckCustomsCode()+ "-" + vo.getManChkDeptName() + "-" + vo.getPerson(), // 按关区、科室和人员分组
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                grouped -> {
                                    // 统计全部唯一key数量
                                    Integer checkCount = Math.toIntExact(grouped.stream()
                                            .map(CheckDetailResponseVo::getOnlyKey)
                                            .distinct()
                                            .count());
                                    // 统计包含“发现异常”的唯一key数量
                                    Integer caughtCount = Math.toIntExact(grouped.stream()
                                            .filter(vo -> ParamsType.DISCOVERY_ANOMALIES.getCode().equals(vo.getCheckResult()))
                                            .map(CheckDetailResponseVo::getOnlyKey)
                                            .distinct()
                                            .count());
                                    // 计算查获率
                                    double caughtRate = checkCount > 0 ? (double) caughtCount / checkCount : 0;

                                    CheckStatisticsVo vo = new CheckStatisticsVo();
                                    vo.setDeptName(grouped.get(0).getCmCheckCustomsCode()+"-"+grouped.get(0).getManChkDeptName());
                                    vo.setCheckPerson(grouped.get(0).getPerson());
                                    vo.setCheckCount(checkCount);
                                    vo.setCaughtCount(caughtCount);
                                    vo.setCaughtRate(caughtRate);
                                    return vo;
                                }
                        )
                ));
    }
}
