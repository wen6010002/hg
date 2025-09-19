package cn.szhg.profile.politicalPortrait.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.ProjectEstablishVO;
import cn.szhg.api.oa.response.data.supervise.SupervisionStatsVO;
import cn.szhg.api.oa.response.data.supervise.XsxcVO;
import cn.szhg.api.oa.service.SuperviseFacadeService;
import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.base.entity.BarChart;
import cn.szhg.base.entity.CompareNumWithName;
import cn.szhg.base.enums.CustomsEnum;
import cn.szhg.profile.politicalPortrait.domain.constant.politicalportrait.PoliticalPortraitConstant;
import cn.szhg.profile.politicalPortrait.domain.constant.supervise.SuperviseConstant;
import cn.szhg.profile.politicalPortrait.domain.entity.politicalportrait.CollectionFile;
import cn.szhg.profile.politicalPortrait.domain.enums.Supervise.FileTypeEnums;
import cn.szhg.profile.politicalPortrait.domain.enums.Supervise.ModuleTableEnums;
import cn.szhg.profile.politicalPortrait.domain.enums.Supervise.ModuleTypeEnums;
import cn.szhg.profile.politicalPortrait.domain.enums.Supervise.XsxcEnums;
import cn.szhg.profile.politicalPortrait.domain.enums.politicalportrait.DocumentType;
import cn.szhg.profile.politicalPortrait.service.PoliticalPortraitService;
import cn.szhg.profile.politicalPortrait.service.SuperviseService;
import cn.szhg.profile.politicalPortrait.vo.politicalportrait.CustomInfoVO;
import cn.szhg.profile.politicalPortrait.vo.supervise.BanWenVO;
import cn.szhg.profile.politicalPortrait.vo.supervise.BanwenNumVO;
import jodd.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 政治生态画像-监督相关
 * 服务实现
 *
 * @author jinwuang
 */
@Service
@RequiredArgsConstructor
public class SuperviseServiceImpl implements SuperviseService {

    private final PoliticalPortraitService politicalPortraitService;

    private final SuperviseFacadeService superviseFacadeService;

    private final SysDeptFacadeService sysDeptFacadeService;

    private final AllClueFacadeService allClueFacadeService;


    @Override
    public List<ProjectEstablishVO> zzjdProjectEstablishment(String module, String unitName, TimeCondition timeCondition) {
        //过滤 监察室和深圳海关
        unitName = politicalPortraitService.filterUnitName(unitName, PoliticalPortraitConstant.NO_STRING);

        String groupName = CustomsEnum.getCustomGroupByName(unitName);
        String tableName = ModuleTableEnums.getTableByModule(module);

        List<ProjectEstablishVO> collect = new ArrayList<>();
        if (StringUtil.equals(tableName, ModuleTableEnums.ZZJD.getTableName())) {
            collect = superviseFacadeService.listGreatDecision(groupName, unitName, timeCondition).getDatas();
        } else if (StringUtil.equals(tableName, ModuleTableEnums.ZXJD.getTableName())) {
            collect = superviseFacadeService.listPatrol(groupName, unitName, timeCondition).getDatas();
        }
        return collect;
    }

    @Override
    public List<BarChart<Integer>> zzjdStatisticSecond(String module, TimeCondition timeCondition) {
        BarChart<Integer> barChart = new BarChart<>();
        List<String> moduleNameList = Arrays.stream(ModuleTypeEnums.values())
                .map(ModuleTypeEnums::getCode)
                .toList();
        if (moduleNameList.contains(module)) {
            barChart = getZzjdStatisticSecondBarChart(module, timeCondition);
        }

        List<String> axis = new ArrayList<>();
        List<Integer> series = new ArrayList<>();

        List<String> xAxis = barChart.getXAxis();
        List<Integer> xSeries = barChart.getSeries();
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
     * 获取监督工作的统计数据柱状图*
     *
     * @param module        模块名称
     * @param timeCondition 时间范围
     * @return 柱状图数据
     */
    private BarChart<Integer> getZzjdStatisticSecondBarChart(String module, TimeCondition timeCondition) {
        List<CustomInfoVO> allCustom = politicalPortraitService.getAllCustom();
        List<String> rcjdFileTypeList = CollUtil.newArrayList(ModuleTypeEnums.RCJD_JDJYS.getCode(),
                ModuleTypeEnums.RCJD_JDJYH.getCode(), ModuleTypeEnums.RCJD_JDBG.getCode(), ModuleTypeEnums.RCJD_ZDYT.getCode(),
                ModuleTypeEnums.RCJD_DYZXT.getCode(), ModuleTypeEnums.RCJD_QTFS.getCode()
        );
        List<String> xAxis = new ArrayList<>();
        List<Integer> series = new ArrayList<>();

        List<CompareNumWithName<Integer>> originData = new ArrayList<>();

        allCustom.forEach(custom -> {
            int num = 0;
            String unitName = custom.getCustomName();
            String groupName = CustomsEnum.getCustomGroupByName(unitName);

            // todo 策略模式
            if (StringUtil.equals(module, ModuleTypeEnums.ZZJD_JDBG.getCode())) {
                //                政治监督立项（落实重大决策部署监督）-监督报告
                num = superviseFacadeService.getGreatDecisionReportNum(groupName, unitName, timeCondition).getData();
            } else if (StringUtil.equals(module, ModuleTypeEnums.ZZJD_FXWT.getCode())) {
                //                政治监督立项（落实重大决策部署监督）-发现问题
                num = superviseFacadeService.getGreatDecisionIssueNum(groupName, unitName, timeCondition).getData();
            } else if (StringUtil.equals(module, ModuleTypeEnums.ZXJD_JDBG.getCode())) {
                //                专项监督立项-监督报告
                num = superviseFacadeService.getPatrolReportNum(groupName, unitName, timeCondition).getData();
            } else if (StringUtil.equals(module, ModuleTypeEnums.ZXJD_FXWT.getCode())) {
                //                专项监督立项-发现问题
                num = superviseFacadeService.getPatrolReportIssueNum(groupName, unitName, timeCondition).getData();
            } else if (rcjdFileTypeList.contains(module)) {
                //                日常监督-文件类型数量
                num = superviseFacadeService.getRcjdLogsMessageReportNumByFileType(FileTypeEnums.getValueByLikeType(module), groupName, unitName, timeCondition).getData();
            }
            originData.add(new CompareNumWithName<>(custom.getSimpleGroupName(), num));
        });
        Map<String, List<CompareNumWithName<Integer>>> collect = originData.stream().collect(Collectors.groupingBy(CompareNumWithName::getName));
        List<CompareNumWithName<Integer>> compareNumWithNames = new ArrayList<>();
        collect.forEach((key, value) -> {
            compareNumWithNames.add(value.getFirst());
        });
        compareNumWithNames.stream().sorted((o1, o2) -> o2.getNumber() - o1.getNumber()).forEach(data -> {
            xAxis.add(data.getName());
            series.add(data.getNumber());
        });
        return new BarChart(xAxis, series);
    }


    @Override
    public List<XsxcVO> listQueryXsxc(String module, String unitName, TimeCondition timeCondition) {
        //过滤 监察室和深圳海关
        unitName = politicalPortraitService.filterUnitName(unitName, PoliticalPortraitConstant.NO_STRING);
        List<XsxcVO> collect = new ArrayList<>();
        //获取所有部门列表
        List<DeptInfo> deptInfoList = sysDeptFacadeService.getDeptList().getDatas();
        List<String> deptAndChildrenIds;
        if(!StrUtil.equals(unitName, PoliticalPortraitConstant.NO_STRING)){
            //获取包含指定部门ID在内的所有子部门ID（包含自己）
            String deptIdByName = sysDeptFacadeService.getDeptIdByName(unitName).getData();
            deptAndChildrenIds = getDeptAndChildrenIds(deptInfoList, deptIdByName);
        }
        else deptAndChildrenIds = deptInfoList.stream().map(DeptInfo::getId).toList();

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


    @Override
    public List<BanWenVO> getImportantDoc(String unitName, TimeCondition timeCondition) {
        //调整格式
        unitName = adjustUnitName(unitName);
        timeCondition.formatTime();

        //todo clickhouse 模块 yueban表 --重要文件 列表查询
        //return unitBanWenDao.getImportantDocBYCusName(unitName, timeCondition);

        return null;
    }

    @Override
    public List<BanWenVO> getWeiBanWen(String unitName, TimeCondition timeCondition){
        //调整格式
        unitName = adjustUnitName(unitName);
        timeCondition.formatTime();

        // todo clickhouse 模块 yueban表 --未阅办人次 列表查询
        //return unitBanWenDao.getWeiBanWenBYCusName(unitName, timeCondition);

        return null;
    }


    @Override
    public BanwenNumVO getBanWenStatistic(String unitName, TimeCondition timeCondition) {
        //调整格式
        unitName = adjustUnitName(unitName);
        //过滤 监察室和深圳海关
        unitName = politicalPortraitService.filterUnitName(unitName, PoliticalPortraitConstant.NO_STRING);

        timeCondition.formatTime();

        // todo clickhouse 模块 yueban表 获取办文统计数据 (重要文件、办公时效、未办阅人数)
//        JSONObject result = new JSONObject();
//        //重要文件
//        result.putAll(unitBanWenDao.getCustomBanWenNumByUnitNameZYWJ(unitName, timeCondition));
//        //办文时效
//        result.putAll(unitBanWenDao.getCustomBanWenNumByUnitNameCSWBY(unitName, timeCondition));
//        //未办阅人次
//        result.putAll(unitBanWenDao.getCustomBanWenNumByUnitNameWBYRC(unitName, timeCondition));

        return null;
    }

    @Override
    public SupervisionStatsVO jdStatisticCount(String unitName, TimeCondition timeCondition) {
        unitName = politicalPortraitService.filterUnitName(unitName, PoliticalPortraitConstant.NO_STRING);
        SupervisionStatsVO data = superviseFacadeService.getSupervisionStats(unitName, timeCondition).getData();
        CollectionFile request = new CollectionFile();
        request.setCustomName(unitName);
        request.setFileType(DocumentType.INSPECTION_REPORT.getDisplayName());
        //巡查报告
        int inspectionReport = politicalPortraitService.listFiles(request).size();
        request.setFileType(DocumentType.AUDIT_REPORT.getDisplayName());
        //审计报告
        int auditReport = politicalPortraitService.listFiles(request).size();
        data.setInspectionReport(inspectionReport);
        data.setAuditReport(auditReport);
        return data;
    }

    /**
     * 调整格式
     */
    private String  adjustUnitName(String unitName){
        if (StrUtil.isNotEmpty(unitName) && unitName.contains(SuperviseConstant.AIR_PORT)) {
            unitName = SuperviseConstant.AIR_PORT;
        }
        if (StrUtil.isNotEmpty(unitName) && unitName.contains(SuperviseConstant.WEN_JIN_DU)) {
            unitName = SuperviseConstant.WEN_JIN_DU;
        }
        return unitName;
    }

}
