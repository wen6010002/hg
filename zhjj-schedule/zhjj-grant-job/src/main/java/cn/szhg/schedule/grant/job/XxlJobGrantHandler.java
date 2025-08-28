package cn.szhg.schedule.grant.job;

import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.ModelInfoWithMenuId;
import cn.szhg.api.admin.response.data.UserDeptInfo;
import cn.szhg.api.admin.service.ModelInfoFacadeService;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.api.admin.service.SysUserDeptFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.utils.RemoteCallWrapper;
import cn.szhg.schedule.grant.domain.constant.DeptCustomCodeConstant;
import cn.szhg.schedule.grant.domain.entity.ModelInfo;
import cn.szhg.schedule.grant.domain.entity.SysUserModelCustoms;
import cn.szhg.schedule.grant.service.ISysUserModelCustomsService;

import com.xxl.job.core.biz.model.ReturnT;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Component;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

import java.util.*;
import java.util.stream.Collectors;

import static cn.szhg.schedule.grant.domain.constant.DeptCustomCodeConstant.deptCustomCode;


@Component
@Slf4j
@RequiredArgsConstructor
public class XxlJobGrantHandler {
    private final DataSourceTransactionManager transactionManager;

    private final SysUserDeptFacadeService userDeptFacadeService;

    private final SysDeptFacadeService deptFacadeService;

    private final ModelInfoFacadeService modelInfoFacadeService;

    private final ISysUserModelCustomsService sysUserModelCustomsServiceImpl;

    @Value("${jcs.leaders}")
    private String[] leaders;
    /**
     * 信息数据监督科、主任、纪检监察一科 部门id
     */
    @Value("${jcs.deptIds}")
    private final String[] jcsDeptIds ;
    /**
     * 工业品中心 人员
     */
    @Value("${industry.leaders}")
    private String[] industryLeaders;
//    @PostConstruct
//    public void init() throws Exception {
//        grantJobHandler();
//    }

    @XxlJob("grantJobHandler")
    public ReturnT<String> grantJobHandler() throws Exception {
        // 初始化事务
        TransactionDefinition def = new DefaultTransactionDefinition();
        TransactionStatus status = transactionManager.getTransaction(def);
        try {
            // 清空权限
            sysUserModelCustomsServiceImpl.truncateSysUserModelCustoms();
            // 查询模型信息
            MultiResponse<ModelInfoWithMenuId> response = modelInfoFacadeService.selectModelInfoWithMenuId();
            List<ModelInfoWithMenuId> modelInfos = response.getDatas();
            //
            List<String> menuIds = modelInfos.stream().map(ModelInfoWithMenuId::getMenuId).toList();
            // 已下发
            List<String> issuedMenuIds = modelInfos.stream().filter(i -> i.getStatus() == 1).map(ModelInfoWithMenuId::getMenuId).toList();
            log.info("授权派驻组");
            grantPaiZhuZu(issuedMenuIds);
            log.info("授权 派组管理一、二、三科的权限");
            grantPaiZhuKe(issuedMenuIds);
            log.info("授权 信息数据监督科、主任、纪检监察一科权限");
            grantXinXiShuJuJianDuKe(menuIds);
            log.info("工业品中心");
            List<String> ckgzMenuIds = modelInfos.stream().filter(modelInfo -> (modelInfo.getStatus() == 1 && modelInfo.getModelName().equals("出口管制实验室检测模型"))).map(ModelInfoWithMenuId::getMenuId).collect(Collectors.toList());
            grantSpecialPeople(ckgzMenuIds);
            transactionManager.commit(status);
        } catch (Exception e) {
            log.info(String.valueOf(e));
            transactionManager.rollback(status);
            e.printStackTrace();
        }
        log.info("结束");
        return new ReturnT<String>("执行成功");
    }


    private void grantSpecialPeople(List<String> menuIds) {
        // 查询信息数据监督科的人
        List<String> specialPeople = new ArrayList<>();
        //修改监督科的人
        specialPeople.addAll(List.of(industryLeaders));
        List<SysUserModelCustoms> sysUserModelCustomsList = new ArrayList<>();
        menuIds.forEach(modelInfo -> {
            specialPeople.forEach(user_id -> {
                SysUserModelCustoms sysUserModelCustoms = new SysUserModelCustoms();
                sysUserModelCustoms.setUserId(user_id);
                sysUserModelCustoms.setCreateBy("system");
                sysUserModelCustoms.setModelId(modelInfo);
                sysUserModelCustoms.setCustomsCode("5300");
                sysUserModelCustomsList.add(sysUserModelCustoms);
            });
        });
        log.info("批量插入:{}", sysUserModelCustomsList.size());
        sysUserModelCustomsServiceImpl.saveBatch(sysUserModelCustomsList);
    }


    private void grantPaiZhuZu(List<String> issuedMenuIds) {

        //  查询 admin
        MultiResponse<DeptInfo> deptInfos = deptFacadeService.getPaiZhuJiJianDeptInfos();
        if (deptInfos == null || deptInfos.getDatas().isEmpty()) {
            log.info("没有查询到派驻组");
            return;
        }
        List<String> deptIds = deptInfos.getDatas().stream()
                .map(DeptInfo::getId)
                .toList();
        List<UserDeptInfo> userDepts = RemoteCallWrapper.call(userDeptFacadeService::getUserDeptsByDeptIds, deptIds, true).getDatas();

        // 根据 deptId 分组
        Map<String, List<UserDeptInfo>> groupedList = userDepts.stream().collect(Collectors.groupingBy(UserDeptInfo::getDeptId));

        // 根据 deptId 批量 授权 关区
        groupedList.entrySet().forEach((entry) -> {
            String deptId = entry.getKey();
            log.info(deptId);
            // 找出本关区的用户
            List<String> userIds = entry.getValue().stream()
                    .map(UserDeptInfo::getUserId)
                    .toList();

            ArrayList<SysUserModelCustoms> sysUserModelCustomsList = new ArrayList<>();
            // 过滤出上线的模型
            userIds.forEach(user_id -> {
                issuedMenuIds.forEach(modelId -> {
                    // 派驻组多个 todo 可以优化一下
                    if (deptCustomCode.get(deptId).contains(",")) {
                        String[] customsCodes = deptCustomCode.get(deptId).split(",");
                        for (String code : customsCodes) {
                            SysUserModelCustoms sysUserModelCustoms = new SysUserModelCustoms();
                            sysUserModelCustoms.setUserId(user_id);
                            sysUserModelCustoms.setCreateBy("system");
                            sysUserModelCustoms.setModelId(modelId);
                            sysUserModelCustoms.setCustomsCode(code);
                            sysUserModelCustomsList.add(sysUserModelCustoms);
                        }
                    } else {
                        SysUserModelCustoms sysUserModelCustoms = new SysUserModelCustoms();
                        sysUserModelCustoms.setUserId(user_id);
                        sysUserModelCustoms.setCreateBy("system");
                        sysUserModelCustoms.setModelId(modelId);
                        sysUserModelCustoms.setCustomsCode(deptCustomCode.get(deptId));
                        sysUserModelCustomsList.add(sysUserModelCustoms);
                    }
                });
            });
            //userDeptMapper.updateCustomCodeByUserId(deptCustomCode.get(deptId), userIds);
            // 批量插入
            log.info("批量插入:{}", sysUserModelCustomsList.size());
            sysUserModelCustomsServiceImpl.saveBatch(sysUserModelCustomsList);
        });
    }

    private void grantXinXiShuJuJianDuKe(List<String> menuIds) {
        // TODO 查询信息数据监督科的人 1912039923256115201
//        List<String> xinXiShuJuJianDuKeDeptIds = List.of("1911712102640504842", "1911712102640504840");
        List<String> xinXiShuJuJianDuKeDeptIds = List.of(jcsDeptIds);
        List<String> xinXiShuJuJianDuKe = RemoteCallWrapper.call(userDeptFacadeService::getUserDeptsByDeptIds, xinXiShuJuJianDuKeDeptIds, true)
                .getDatas().stream()
                .map(UserDeptInfo::getUserId)
                .collect(Collectors.toList());
        xinXiShuJuJianDuKe.addAll(List.of(leaders));

        List<SysUserModelCustoms> sysUserModelCustomsList = new ArrayList<>();
        menuIds.forEach(modelInfo -> {
            xinXiShuJuJianDuKe.forEach(user_id -> {
                SysUserModelCustoms sysUserModelCustoms = new SysUserModelCustoms();
                sysUserModelCustoms.setUserId(user_id);
                sysUserModelCustoms.setCreateBy("system");
                sysUserModelCustoms.setModelId(modelInfo);
                sysUserModelCustoms.setCustomsCode("5300");
                sysUserModelCustomsList.add(sysUserModelCustoms);
            });
        });
        log.info("批量插入:{}", sysUserModelCustomsList.size());
        sysUserModelCustomsServiceImpl.saveBatch(sysUserModelCustomsList);
    }

    private void grantPaiZhuKe(List<String> menuIds) {
        // 查询派驻监督一、二、三科
        //  查询 admin
        MultiResponse<DeptInfo> deptInfos = deptFacadeService.getPaiZhuJianDuGuanLiDeptInfos();
        if (deptInfos == null || deptInfos.getDatas().isEmpty()) {
            log.info("没有查询到派驻组");
            return;
        }
        Map<String, String> deptNameById = deptInfos.getDatas().stream().collect(Collectors.toMap(DeptInfo::getId, DeptInfo::getName));
        log.info("部门名称{}", deptNameById);
        List<String> deptIds = deptInfos.getDatas().stream()
                .map(DeptInfo::getId)
                .toList();
        List<UserDeptInfo> paiZhuKe = RemoteCallWrapper.call(userDeptFacadeService::getUserDeptsByDeptIds, deptIds, true).getDatas();
//        log.info(String.valueOf(paiZhuKe));
        List<SysUserModelCustoms> sysUserModelCustomsList = new ArrayList<>();
        menuIds.forEach(modelInfo -> {
            paiZhuKe.forEach(userDept -> {
                Set<String> resultSet;
                switch (deptNameById.getOrDefault(userDept.getDeptId(), "")) {
                    // 	派驻监督管理一科
                    case "派驻监督管理一科": {
                        resultSet = Arrays.stream(DeptCustomCodeConstant.jgYkDeptIds).collect(Collectors.toSet());
                        break;
                    }
                    // 	派驻监督管理二科
                    case "派驻监督管理二科": {
                        resultSet = Arrays.stream(DeptCustomCodeConstant.jgEkDeptIds).collect(Collectors.toSet());
                        break;
                    }
                    // 派驻监督管理三科
                    case "派驻监督管理三科": {
                        resultSet = Arrays.stream(DeptCustomCodeConstant.jgSkDeptIds).collect(Collectors.toSet());
                        break;
                    }
                    default: {
                        resultSet = new HashSet<>();
                    }
                }
//                log.info(String.valueOf(resultSet));
                resultSet.forEach(i -> {
                    SysUserModelCustoms sysUserModelCustoms = new SysUserModelCustoms();
                    sysUserModelCustoms.setUserId(userDept.getUserId());
                    sysUserModelCustoms.setCreateBy("system");
                    sysUserModelCustoms.setModelId(modelInfo);
                    sysUserModelCustoms.setCustomsCode(i);
                    sysUserModelCustomsList.add(sysUserModelCustoms);
                });
            });
        });
        log.info("批量插入:{}", sysUserModelCustomsList.size());
        sysUserModelCustomsServiceImpl.saveBatch(sysUserModelCustomsList);
    }


}
