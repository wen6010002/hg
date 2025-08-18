package cn.szhg.profile.politicalportrait.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.base.entity.BarChart;
import cn.szhg.base.entity.CompareNumWithName;
import cn.szhg.profile.politicalportrait.domain.entity.politicalportrait.TimeCondition;
import cn.szhg.base.enums.CustomsEnum;
import cn.szhg.base.enums.ModuleTableEnums;
import cn.szhg.profile.politicalportrait.domain.constant.politicalportrait.PoliticalPortraitConstant;
import cn.szhg.profile.politicalportrait.domain.constant.supervise.SuperviseConstant;
import cn.szhg.profile.politicalportrait.vo.politicalportrait.CustomInfoVO;
import cn.szhg.profile.politicalportrait.vo.supervise.BanWenVO;
import cn.szhg.profile.politicalportrait.vo.supervise.BanwenNumVO;
import cn.szhg.profile.politicalportrait.vo.supervise.ProjectEstablishVO;
import cn.szhg.profile.politicalportrait.vo.supervise.XsxcVO;
import cn.szhg.profile.politicalportrait.domain.enums.Supervise.ModuleTypeEnums;
import cn.szhg.profile.politicalportrait.service.PoliticalPortraitService;
import cn.szhg.profile.politicalportrait.service.SuperviseService;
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

    @Override
    public List<ProjectEstablishVO> zzjdProjectEstablishment(String module, String unitName, TimeCondition timeCondition) {
        //过滤 监察室和深圳海关
        unitName = politicalPortraitService.filterUnitName(unitName, PoliticalPortraitConstant.NO_STRING);

        String groupName = CustomsEnum.getCustomGroupByName(unitName);
        String tableName = ModuleTableEnums.getTableByModule(module);

        //todo 查询bus_jdgz_zzjd_logs_message、bus_zzjd_zxjd_project_approval 位于zhjj_oa数据库
//        List<ProjectEstablishment> collect = new ArrayList<>();
//        if (StringUtil.equals(tableName, ModuleTableEnums.ZZJD.getTableName())) {
//            collect = unitMapper.listGreatDecision(unitName, groupName, timeCondition);
//        } else if (StringUtil.equals(tableName, ModuleTableEnums.ZXJD.getTableName())) {
//            collect = unitMapper.listPatrol(unitName, groupName, timeCondition);
//        }
//        return collect;
        return null;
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

            // todo zhjj_oa 数据库 ，获取各项数量, bus_jdgz_zzjd_logs_message、bus_zzjd_rcjd_logs_issue等表
//            if (StringUtil.equals(module, ModuleName.ZZJD_JDBG.getCode())) {
//                //                政治监督立项（落实重大决策部署监督）-监督报告
//                num = unitMapper.getGreatDecisionReportNum(unitName, groupName, timeCondition);
//            } else if (StringUtil.equals(module, ModuleName.ZZJD_FXWT.getCode())) {
//                //                政治监督立项（落实重大决策部署监督）-发现问题
//                num = unitMapper.getGreatDecisionIssueNum(unitName, groupName, timeCondition);
//            } else if (StringUtil.equals(module, ModuleName.ZXJD_JDBG.getCode())) {
//                //                专项监督立项-监督报告
//                num = unitMapper.getPatrolReportNum(unitName, groupName, timeCondition);
//            } else if (StringUtil.equals(module, ModuleName.ZXJD_FXWT.getCode())) {
//                //                专项监督立项-发现问题
//                num = unitMapper.getPatrolReportIssueNum(unitName, groupName, timeCondition);
//            } else if (rcjdFileTypeList.contains(module)) {
//                //                日常监督-文件类型数量
//                num = unitMapper.getRcjdLogsMessageReportNumByFileType(unitName, groupName, timeCondition, FileTypeEnums.getValueByLikeType(module));
//            }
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

        String groupName = CustomsEnum.getCustomGroupByName(unitName);

        // todo zhjj_oa 数据库 获取相关信息
//        List<XsxcEntity> collect = new ArrayList<>();
//        if (StrUtil.equals(module, XsxcEnums.ZGLS.getCode())) {
//            // 整改落实
//            collect = unitMapper.listRectification(unitName, groupName, timeCondition);
//        } else if (StrUtil.equals(module, XsxcEnums.JDRZ.getCode())) {
//            // 监督日志
//            collect = unitMapper.listSuperviseLog(unitName, groupName, timeCondition);
//        } else if (StrUtil.equals(module, XsxcEnums.LHDF.getCode())) {
//            // 量化打分
//            collect = unitMapper.listExamine(unitName, groupName, timeCondition);
//        }
//        return collect;
        return null;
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
    public Object zzjdStatistic(String unitName, TimeCondition timeCondition) {

        unitName = politicalPortraitService.filterUnitName(unitName, PoliticalPortraitConstant.NO_STRING);
//        String groupName = CustomsEnum.getCustomGroupByName(unitName);
//        List<Map<String, Object>> collect = unitMapper.getRcjdLogsMessageReportNum(unitName, groupName, timeCondition);
//        return collect;

        // todo 查zhjj_oa数据库 统计bus_zzjd_rcjd_logs_message表中，按is_zfjdjys字段分组的报告数量

        return null;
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
