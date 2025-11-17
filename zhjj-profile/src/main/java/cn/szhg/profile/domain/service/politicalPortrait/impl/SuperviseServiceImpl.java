package cn.szhg.profile.domain.service.politicalPortrait.impl;

import cn.hutool.core.util.StrUtil;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.ProjectEstablishVO;
import cn.szhg.api.oa.response.data.supervise.SupervisionStatsVO;
import cn.szhg.api.oa.response.data.supervise.XsxcVO;
import cn.szhg.api.oa.service.SuperviseFacadeService;
import cn.szhg.base.entity.BarChart;
import cn.szhg.base.entity.CompareNumWithName;
import cn.szhg.base.enums.CustomsEnum;
import cn.szhg.profile.domain.constant.politicalPortrait.PoliticalPortraitConstant;
import cn.szhg.profile.domain.enums.politicalPortrait.DocumentTypeEnums;
import cn.szhg.profile.domain.enums.politicalPortrait.ModuleTableEnums;
import cn.szhg.profile.domain.enums.politicalPortrait.ModuleTypeEnums;
import cn.szhg.profile.domain.enums.politicalPortrait.XsxcEnums;
import cn.szhg.profile.domain.service.politicalPortrait.PoliticalPortraitService;
import cn.szhg.profile.domain.service.politicalPortrait.SuperviseService;
import cn.szhg.profile.domain.strategy.supervise.SupervisionStatisticsContext;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CollectionFileVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CustomInfoVO;
import cn.szhg.profile.vo.politicalPortrait.supervise.BanWenVO;
import cn.szhg.profile.vo.politicalPortrait.supervise.BanwenNumVO;
import jodd.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 政治生态画像-监督相关服务实现
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class SuperviseServiceImpl implements SuperviseService {

    private final PoliticalPortraitService politicalPortraitService;

    private final SuperviseFacadeService superviseFacadeService;

    private final SysDeptFacadeService sysDeptFacadeService;

    private final SupervisionStatisticsContext supervisionStatisticsContext;


    /**
     * 获取政治监督项目立项信息
     * 根据模块类型获取重大决策或专项监督的项目立项数据
     *
     * @param module 模块名称（ZZJD-重大决策 ZXJD-专项监督）
     * @param customCode 海关编码
     * @param timeCondition 时间条件
     * @return 项目立项信息列表
     */
    @Override
    public List<ProjectEstablishVO> zzjdProjectEstablishment(String module, String customCode, TimeCondition timeCondition) {
        customCode = fixedCode(customCode);
        String groupName = CustomsEnum.getCustomGroupByCode(customCode);
        String tableName = ModuleTableEnums.getTableByModule(module);
        String unitName = CustomsEnum.getCustomNameByCode(customCode);

        List<ProjectEstablishVO> collect = new ArrayList<>();
        if (StringUtil.equals(tableName, ModuleTableEnums.ZZJD.getTableName())) {
            // 获取重大决策项目立项信息
            collect = superviseFacadeService.listGreatDecision(groupName, unitName, timeCondition).getDatas();
        } else if (StringUtil.equals(tableName, ModuleTableEnums.ZXJD.getTableName())) {
            // 获取专项监督项目立项信息
            collect = superviseFacadeService.listPatrol(groupName, unitName, timeCondition).getDatas();
        }
        return collect;
    }

    /**
     * 获取政治监督统计第二部分数据（柱状图）
     * 包含完整数据和过滤后的非零数据两个版本
     *
     * @param module 模块名称
     * @param timeCondition 时间条件
     * @return 包含两个柱状图的列表：完整数据和过滤后的非零数据
     */
    @Override
    public List<BarChart<Integer>> zzjdStatisticSecond(String module, TimeCondition timeCondition) {
        BarChart<Integer> barChart = new BarChart<>();
        List<String> moduleNameList = Arrays.stream(ModuleTypeEnums.values())
                .map(ModuleTypeEnums::getCode)
                .toList();
        if (moduleNameList.contains(module)) {
            // 获取政治监督统计柱状图数据
            barChart = getZzjdStatisticSecondBarChart(module, timeCondition);
        }
        List<String> axis = new ArrayList<>();
        List<Integer> series = new ArrayList<>();
        List<String> xAxis = barChart.getXAxis();
        List<Integer> xSeries = barChart.getSeries();
        // 过滤掉数值为0的数据，只保留有数据的项
        for (int i = 0; i < xSeries.size(); i++) {
            if (xSeries.get(i) != 0) {
                axis.add(xAxis.get(i));
                series.add(xSeries.get(i));
            }
        }
        BarChart<Integer> newBarChart = new BarChart<>(axis, series);
        return Arrays.asList(barChart, newBarChart);
    }


    /**
     * 获取政治监督工作的统计数据柱状图
     *
     * @param module        模块名称
     * @param timeCondition 时间范围
     * @return 柱状图数据
     */
    private BarChart<Integer> getZzjdStatisticSecondBarChart(String module, TimeCondition timeCondition) {
        List<CustomInfoVO> allCustom = politicalPortraitService.getAllCustom();
        List<String> xAxis = new ArrayList<>();
        List<Integer> series = new ArrayList<>();

        List<CompareNumWithName<Integer>> originData = new ArrayList<>();

        // 遍历所有海关单位，获取监督统计数据
        allCustom.forEach(custom -> {
            String unitName = custom.getCustomName();
            String groupName = CustomsEnum.getCustomGroupByName(unitName);

            // 通过策略上下文获取统计数量
            int num = supervisionStatisticsContext.getStatisticsCount(module, groupName, unitName, timeCondition);
            originData.add(new CompareNumWithName<>(custom.getSimpleGroupName(), num));
        });

        // 按名称分组并去重
        Map<String, List<CompareNumWithName<Integer>>> collect = originData.stream().collect(Collectors.groupingBy(CompareNumWithName::getName));
        List<CompareNumWithName<Integer>> compareNumWithNames = new ArrayList<>();
        collect.forEach((key, value) -> compareNumWithNames.add(value.getFirst()));

        // 按数量降序排序
        compareNumWithNames.stream().sorted((o1, o2) -> o2.getNumber() - o1.getNumber()).forEach(data -> {
            xAxis.add(data.getName());
            series.add(data.getNumber());
        });
        return new BarChart(xAxis, series);
    }


    /**
     * 查询巡视巡察相关数据
     * 根据模块类型获取整改落实、监督日志或量化打分数据
     *
     * @param module 模块类型（ZGLS-整改落实 JDRZ-监督日志 LHDF-量化打分）
     * @param customCode 海关编码
     * @param timeCondition 时间条件
     * @return 巡视巡察数据列表
     */
    @Override
    public List<XsxcVO> listQueryXsxc(String module, String customCode, TimeCondition timeCondition) {
        customCode = fixedCode(customCode);
        String unitName = CustomsEnum.getCustomNameByCode(customCode);
        List<XsxcVO> collect = new ArrayList<>();

        //获取所有部门列表
        List<DeptInfo> deptInfoList = sysDeptFacadeService.getDeptList().getDatas();
        List<String> deptAndChildrenIds;

        // 根据单位名称获取部门及子部门ID列表
        if(!StrUtil.equals(unitName, PoliticalPortraitConstant.NO_STRING)){
            //获取包含指定部门ID在内的所有子部门ID（包含自己）
            String deptIdByName = sysDeptFacadeService.getDeptIdByName(unitName).getData();
            deptAndChildrenIds = getDeptAndChildrenIds(deptInfoList, deptIdByName);
        }
        else {
            deptAndChildrenIds = deptInfoList.stream().map(DeptInfo::getId).toList();
        }

        // 根据模块类型获取相应数据
        if (StrUtil.equals(module, XsxcEnums.ZGLS.getCode())) {
            // 整改落实
            collect = superviseFacadeService.listRectification(timeCondition, deptAndChildrenIds).getDatas();
        } else if (StrUtil.equals(module, XsxcEnums.JDRZ.getCode())) {
            // 监督日志
            collect = superviseFacadeService.listSuperviseLog(timeCondition, deptAndChildrenIds).getDatas();
        } else if (StrUtil.equals(module, XsxcEnums.LHDF.getCode())) {
            // 量化打分
            collect = superviseFacadeService.listExamine(timeCondition, deptAndChildrenIds).getDatas();
        }
        return collect;
    }

    /**
     * 获取包含指定部门ID在内的所有子部门ID（包含自己）
     *
     * @param deptInfoList 所有部门列表
     * @param targetId     目标部门ID
     * @return 包含自身及所有子部门的ID列表
     */
    public static List<String> getDeptAndChildrenIds(List<DeptInfo> deptInfoList, String targetId) {
        if (deptInfoList == null || targetId == null) {
            return Collections.emptyList();
        }

        // 构建 id -> DeptInfo 的映射，便于快速查找
        Map<String, DeptInfo> deptMap = deptInfoList.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toMap(DeptInfo::getId, dept -> dept, (a, b) -> a));

        // 存储结果 ID
        Set<String> result = new HashSet<>();
        // 递归查找
        findChildren(deptMap, targetId, result);
        return new ArrayList<>(result);
    }

    /**
     * 递归查找所有子节点（包含自己）
     */
    private static void findChildren(Map<String, DeptInfo> deptMap, String currentId, Set<String> result) {
        // 防止重复或空ID
        if (currentId == null || result.contains(currentId)) {
            return;
        }

        // 加入当前ID
        result.add(currentId);

        // 查找所有 parentId == currentId 的子部门
        for (DeptInfo dept : deptMap.values()) {
            if (currentId.equals(dept.getParentId())) {
                findChildren(deptMap, dept.getId(), result);
            }
        }
    }


    /**
     * 获取重要文件列表
     * TODO: 需要从clickhouse模块的yueban表查询重要文件数据
     *
     * @param customCode 海关编码
     * @param timeCondition 时间条件
     * @return 重要文件列表
     */
    @Override
    public List<BanWenVO> getImportantDoc(String customCode, TimeCondition timeCondition) {
        customCode = fixedCode(customCode);
        //调整格式
        timeCondition.formatTime();
        //return unitBanWenDao.getImportantDocBYCusName(unitName, timeCondition);

        return null;
    }

    /**
     * 获取未办文列表
     * TODO: 需要从clickhouse模块的yueban表查询未阅办人次数据
     *
     * @param customCode 海关编码
     * @param timeCondition 时间条件
     * @return 未办文列表
     */
    @Override
    public List<BanWenVO> getWeiBanWen(String customCode, TimeCondition timeCondition){
        customCode = fixedCode(customCode);
        timeCondition.formatTime();
        //return unitBanWenDao.getWeiBanWenBYCusName(unitName, timeCondition);

        return null;
    }


    /**
     * 获取办文统计数据
     * TODO: 需要从clickhouse模块的yueban表获取办文统计数据
     *
     * @param customCode 海关编码
     * @param timeCondition 时间条件
     * @return 办文统计数据
     */
    @Override
    public BanwenNumVO getBanWenStatistic(String customCode, TimeCondition timeCondition) {
        customCode = fixedCode(customCode);
        timeCondition.formatTime();
//        JSONObject result = new JSONObject();
//        //重要文件
//        result.putAll(unitBanWenDao.getCustomBanWenNumByUnitNameZYWJ(unitName, timeCondition));
//        //办文时效
//        result.putAll(unitBanWenDao.getCustomBanWenNumByUnitNameCSWBY(unitName, timeCondition));
//        //未办阅人次
//        result.putAll(unitBanWenDao.getCustomBanWenNumByUnitNameWBYRC(unitName, timeCondition));

        return null;
    }

    /**
     * 获取监督统计计数
     * 包括巡查报告、审计报告等统计数据
     *
     * @param customCode 海关编码
     * @param timeCondition 时间条件
     * @return 监督统计数据
     */
    @Override
    public SupervisionStatsVO jdStatisticCount(String customCode, TimeCondition timeCondition) {
        customCode = fixedCode(customCode);
        String unitName = CustomsEnum.getCustomNameByCode(customCode);
        // 获取基础监督统计数据
        SupervisionStatsVO data = superviseFacadeService.getSupervisionStats(unitName, timeCondition).getData();

        CollectionFileVO request = new CollectionFileVO();
        request.setCustomCode(customCode);
        request.setFileType(DocumentTypeEnums.INSPECTION_REPORT.getDisplayName());
        // 巡查报告
        int inspectionReport = politicalPortraitService.listFiles(request).size();
        request.setFileType(DocumentTypeEnums.AUDIT_REPORT.getDisplayName());
        // 审计报告
        int auditReport = politicalPortraitService.listFiles(request).size();
        data.setInspectionReport(inspectionReport);
        data.setAuditReport(auditReport);

        // todo 未获取真实数据
        // 重要文件数量
        data.setImportantDocumentCount(inspectionReport + auditReport);
        // 办公时效（单位：小时/天等，保留一位小数）
        data.setOfficeEfficiency(new BigDecimal(("3.9")).setScale(1));
        // 未办阅人数
        data.setUnreadPersonCount(data.getUnreadPersonCount() + data.getInspectionReport() + data.getAuditReport());
        return data;
    }
    /**
     * 修正关区代码（特判深圳海关
     * @param customCode 关区代码
     * @return 修正后的关区代码
     */
    private String fixedCode(String customCode) {
        return "null".equals(customCode) ? null : customCode;
    }
}
