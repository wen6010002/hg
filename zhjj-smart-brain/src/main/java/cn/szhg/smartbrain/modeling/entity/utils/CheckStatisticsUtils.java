package cn.szhg.smartbrain.modeling.entity.utils;


import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.FreightInspectionVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseLocalVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelResponseDetailVo;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckInsApprovalVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckStatisticsVo;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 统计查验数据总览工具
 * */
@Slf4j
public class CheckStatisticsUtils {

    /**
     * 查验集中度、查验改派集中度
     * 根据查验详情数据分组统计查验次数、查获次数和查获率
     * @param list 查验详情数据列表
     * @return 分组统计结果
     */
    public  static Map<String, CheckStatisticsVo> groupAndCount(List<CheckDetailResponseVo> list) {

        return list.stream()
                .collect(Collectors.groupingBy(
                        vo -> vo.getCmCheckCustomsCode()+ "-" + vo.getManChkDeptName() + "-" + vo.getOnlyPerson(), // 按关区、科室和人员分组
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                grouped -> {
                                    // 统计全部唯一key数量
                                    int checkCount = Math.toIntExact(grouped.stream()
                                            .map(CheckDetailResponseVo::getOnlyKey)
                                            .distinct()
                                            .count());
                                    // 统计包含“发现异常”的唯一key数量
                                    int caughtCount = Math.toIntExact(grouped.stream()
                                            .filter(vo -> ParamsType.DISCOVERY_ANOMALIES.getCode().equals(vo.getCheckResult()))
                                            .map(CheckDetailResponseVo::getOnlyKey)
                                            .distinct()
                                            .count());
                                    // 计算查获率
                                    double caughtRate = checkCount > 0 ? (double) caughtCount / checkCount : 0;

                                    CheckStatisticsVo vo = new CheckStatisticsVo();
                                    vo.setDeptName(grouped.get(0).getCmCheckCustomsCode()+"-"+grouped.get(0).getManChkDeptName());
                                    vo.setCheckPerson(grouped.get(0).getOnlyPerson());
                                    vo.setCheckCount(checkCount);
                                    vo.setCaughtCount(caughtCount);
                                    vo.setCaughtRate(caughtRate);
                                    return vo;
                                }
                        )
                ));
    }

    /**
     * 审像集中度
     * 根据查验详情数据分组统计查验次数、查获次数和查获率
     * @param list 查验详情数据列表
     * @return 分组统计结果
     */
    public  static Map<String, CheckStatisticsVo> groupAndCountImage(List<CheckDetailResponseVo> list) {

        return list.stream()
                .collect(Collectors.groupingBy(
                        FreightInspectionVo::getOnlyPerson, // 按人员分组
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                grouped -> {
                                    /* 统计全部唯一key数量 */
                                    int checkCount = Math.toIntExact(grouped.stream()
                                            .map(CheckDetailResponseVo::getOnlyKey)
                                            .distinct()
                                            .count());
                                    /* 统计包含“发现异常”的唯一key数量 */
                                    int caughtCount = Math.toIntExact(grouped.stream()
                                            .filter(vo -> ParamsType.DISCOVERY_ANOMALIES.getCode().equals(vo.getCheckResult()))
                                            .map(CheckDetailResponseVo::getOnlyKey)
                                            .distinct()
                                            .count());
                                    /* 计算查获率 */
                                    double caughtRate = checkCount > 0 ? (double) caughtCount / checkCount : 0;

                                    CheckStatisticsVo vo = new CheckStatisticsVo();
                                    vo.setDeptName(null);
                                    vo.setCheckPerson(grouped.get(0).getOnlyPerson());
                                    vo.setCheckCount(checkCount);
                                    vo.setCaughtCount(caughtCount);
                                    vo.setCaughtRate(caughtRate);
                                    return vo;
                                }
                        )
                ));
    }


    /**
     * 车道集中度
     * 根据查验详情数据分组统计查验次数、查获次数和查获率
     * @param list 查验详情数据列表
     * @return 分组统计结果
     */
    public  static Map<String, CheckStatisticsVo> groupAndCountTravel(List<TravelResponseDetailVo> list) {

        return list.stream()
                .collect(Collectors.groupingBy(
                        vo -> vo.getCustomsCode()+ "-" + vo.getTravelChkDeptName() + "-" + vo.getOnlyPerson(), // 按关区、科室和人员分组
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                grouped -> {
                                    /* 统计全部唯一key数量 */
                                    int checkCount = Math.toIntExact(grouped.stream()
                                            .map(TravelResponseDetailVo::getOnlyKey)
                                            .distinct()
                                            .count());
                                    /* 统计包含“发现异常”的唯一key数量 */
                                    int caughtCount = Math.toIntExact(grouped.stream()
                                            .filter(vo -> ParamsType.DISCOVERY_ANOMALIES.getCode().equals(vo.getInspectionResult()))
                                            .map(TravelResponseDetailVo::getOnlyKey)
                                            .distinct()
                                            .count());
                                    /* 计算查获率 */
                                    double caughtRate = checkCount > 0 ? (double) caughtCount / checkCount : 0;

                                    CheckStatisticsVo vo = new CheckStatisticsVo();
                                    vo.setDeptName(grouped.get(0).getCustomsCode()+"-"+grouped.get(0).getTravelChkDeptName());
                                    vo.setCheckPerson(grouped.get(0).getOnlyPerson());
                                    vo.setCheckCount(checkCount);
                                    vo.setCaughtCount(caughtCount);
                                    vo.setCaughtRate(caughtRate);
                                    return vo;
                                }
                        )
                ));
    }


    /**
     * 根据查验审批分布数据分组统计查验次数
     *
     * @param list 查验详情数据列表
     * @return 分组统计结果
     */
    public  static Map<String, CheckInsApprovalVo> groupAndApprovalCount(List<CheckDetailResponseVo> list) {

        // 按关区和科室分组，统计唯一 onlyKey 数量
        Map<String, Integer> customsDeptKeyCount = list.stream()
                .collect(Collectors.groupingBy(
                        vo -> vo.getCmCheckCustomsCode() + "-" + vo.getManChkDeptName(),
                        Collectors.collectingAndThen(
                                Collectors.mapping(CheckDetailResponseVo::getOnlyKey, Collectors.toSet()),
                                Set::size
                        )
                ));

        // 按关区、科室和人员分组，统计唯一 onlyKey 数量
        return list.stream()
                .collect(Collectors.groupingBy(
                        vo -> vo.getCmCheckCustomsCode() + "-" + vo.getManChkDeptName() + "-" + vo.getOnlyPerson(),
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                grouped -> {
                                    // 统计全部唯一 onlyKey 数量
                                    Integer checkCount = Math.toIntExact(grouped.stream()
                                            .map(CheckDetailResponseVo::getOnlyKey)
                                            .distinct()
                                            .count());
                                    // 获取关区和科室的唯一 onlyKey 数量
                                    String customsDeptKey = grouped.get(0).getCmCheckCustomsCode() + "-" + grouped.get(0).getManChkDeptName();
                                    Integer totalCheckCount = customsDeptKeyCount.get(customsDeptKey);

                                    // 计算比例
                                    double ratio = (double) checkCount / totalCheckCount;

                                    // 构建结果对象
                                    CheckInsApprovalVo vo = new CheckInsApprovalVo();
                                    vo.setDeptName(grouped.get(0).getCmCheckCustomsCode() + "-" + grouped.get(0).getManChkDeptName());
                                    vo.setCheckPerson(grouped.get(0).getOnlyPerson());
                                    vo.setCheckCount(checkCount);
                                    vo.setRatio(ratio);
                                    return vo;
                                }
                        )
                ));
    }

    /**
     * 查验集中度、查验改派集中度
     * 根据人员类型是查验人员进行双倍赋值
     * @param list 查验详情数据列表
     * @return 双倍结果
     */

    public static List<CheckDetailResponseVo> splitAndAddOnlyName(List<CheckDetailResponseVo> list) {
        List<CheckDetailResponseVo> resultList = new ArrayList<>();

        for (CheckDetailResponseVo vo : list) {
            // 处理第一个查验人员
            if (vo.getManChkPersonFirst() != null) {
                vo.setOnlyPerson(vo.getManChkPersonFirst());
                resultList.add(vo);
            }

            // 处理第二个查验人员
            if (vo.getManChkPersonSecond() != null) {
                try {
                    CheckDetailResponseVo clonedVo = (CheckDetailResponseVo) vo.clone();
                    clonedVo.setOnlyPerson(vo.getManChkPersonSecond());
                    resultList.add(clonedVo);
                } catch (CloneNotSupportedException e) {
                    log.error("查验人员克隆失败"+e);
                    throw new RuntimeException(e);
                }
            }
        }
        return resultList;
    }


    /**
     * 审像集中度
     * 根据人员类型是查验人员进行双倍赋值
     * @param list 查验详情数据列表
     * @return 双倍结果
     */

    public static List<CheckDetailResponseVo> splitAndAddOnlyNameImage(List<CheckDetailResponseVo> list) {
        List<CheckDetailResponseVo> resultList = new ArrayList<>();

        for (CheckDetailResponseVo vo : list) {
            // 处理第一个查验人员
            if (vo.getMacChkPersonFirst() != null) {
                vo.setOnlyPerson(vo.getMacChkPersonFirst());
                resultList.add(vo);
            }

            // 处理第二个查验人员
            if (vo.getMacChkPersonSecond() != null) {
                try {
                    CheckDetailResponseVo clonedVo = (CheckDetailResponseVo) vo.clone();
                    clonedVo.setOnlyPerson(vo.getMacChkPersonSecond());
                    resultList.add(clonedVo);
                } catch (CloneNotSupportedException e) {
                    log.error("查验人员克隆失败"+e);
                    throw new RuntimeException(e);
                }
            }
        }
        return resultList;
    }


    /**
     * 跨境电商查验集中度
     * 根据人员类型是查验人员进行双倍赋值
     * @param list 查验详情数据列表
     * @return 双倍结果
     */

    public static List<CrossFocusDetailResponseVo> splitAndAddOnlyNameCross(List<CrossFocusDetailResponseVo> list) {
        List<CrossFocusDetailResponseVo> resultList = new ArrayList<>();

        for (CrossFocusDetailResponseVo vo : list) {
            // 处理第一个查验人员
            if (vo.getChkPersonFirst() != null) {
                vo.setOnlyPerson(vo.getChkPersonFirst());
                resultList.add(vo);
            }

            // 处理第二个查验人员
            if (vo.getChkPersonSecond() != null) {
                try {
                    CrossFocusDetailResponseVo clonedVo = (CrossFocusDetailResponseVo) vo.clone();
                    clonedVo.setOnlyPerson(vo.getChkPersonSecond());
                    resultList.add(clonedVo);
                } catch (CloneNotSupportedException e) {
                    log.error("查验人员克隆失败"+e);
                    throw new RuntimeException(e);
                }
            }
        }
        return resultList;
    }


    /**
     * 邮件查验集中度
     * 根据人员类型是查验人员进行双倍赋值
     * @param list 查验详情数据列表
     * @return 双倍结果
     */

    public static List<MailDetailResponseLocalVo>  splitAndAddOnlyNameMail(List<MailDetailResponseLocalVo>  list) {
        List<MailDetailResponseLocalVo> resultList = new ArrayList<>();

        for (MailDetailResponseLocalVo vo : list) {
            // 处理第一个查验人员
            if (vo.getCheckPersonFirst() != null) {
                vo.setOnlyPerson(vo.getCheckPersonFirst());
                resultList.add(vo);
            }

            // 处理第二个查验人员
            if (vo.getCheckPersonSecond() != null) {
                try {
                    MailDetailResponseLocalVo clonedVo = (MailDetailResponseLocalVo) vo.clone();
                    clonedVo.setOnlyPerson(vo.getCheckPersonSecond());
                    resultList.add(clonedVo);
                } catch (CloneNotSupportedException e) {
                    log.error("查验人员克隆失败"+e);
                    throw new RuntimeException(e);
                }
            }
        }
        return resultList;
    }


    /**
     * 车道集中度
     * 根据人员类型是查验人员进行双倍赋值
     * @param list 查验详情数据列表
     * @return 双倍结果
     */

    public static List<TravelResponseDetailVo> splitAndAddOnlyNameTravel(List<TravelResponseDetailVo> list) {
        List<TravelResponseDetailVo> resultList = new ArrayList<>();

        for (TravelResponseDetailVo vo : list) {
            // 处理第一个查验人员
            if (vo.getInspectionUserFirst() != null) {
                vo.setOnlyPerson(vo.getInspectionUserFirst());
                resultList.add(vo);
            }

            // 处理第二个查验人员
            if (vo.getInspectionUserSecond() != null) {
                try {
                    TravelResponseDetailVo clonedVo = (TravelResponseDetailVo) vo.clone();
                    clonedVo.setOnlyPerson(vo.getInspectionUserSecond());
                    resultList.add(clonedVo);
                } catch (CloneNotSupportedException e) {
                    log.error("查验人员克隆失败"+e);
                    throw new RuntimeException(e);
                }
            }
        }
        return resultList;
    }
}
