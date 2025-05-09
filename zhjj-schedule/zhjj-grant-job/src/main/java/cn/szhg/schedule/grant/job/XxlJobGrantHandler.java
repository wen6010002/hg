package cn.szhg.schedule.grant.job;

import cn.szhg.schedule.grant.domain.constant.DeptCustomCodeConstant;
import cn.szhg.schedule.grant.domain.dto.DeptIdAndUserId;
import cn.szhg.schedule.grant.domain.entity.ModelInfo;
import cn.szhg.schedule.grant.domain.entity.SysUserModelCustoms;
import cn.szhg.schedule.grant.infrastructure.mysql.mapper.ModelInfoMapper;
import cn.szhg.schedule.grant.infrastructure.mysql.mapper.UserDeptMapper;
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

    private final UserDeptMapper userDeptMapper;

    private final ModelInfoMapper modelInfoMapper;

    private final ISysUserModelCustomsService sysUserModelCustomsServiceImpl;

    @Value("${jcs.leaders}")
    private String[] leaders;

    @XxlJob("grantJobHandler")
    public ReturnT<String> grantJobHandler() throws Exception {
        // 初始化事务
        TransactionDefinition def = new DefaultTransactionDefinition();
        TransactionStatus status = transactionManager.getTransaction(def);
        try {
            // 清空权限
            sysUserModelCustomsServiceImpl.truncateSysUserModelCustoms();
            // 查询模型信息
            List<ModelInfo> modelInfos = modelInfoMapper.selectListMyself();
            // 已下发
            List<ModelInfo> issuedCollect = modelInfos.stream().filter(i -> i.getStatus() == 1).collect(Collectors.toList());
            log.info("授权派驻组");
            grantPaiZhuZu(issuedCollect);
            log.info("授权 派组管理一、二、三科的权限");
            grantPaiZhuKe(issuedCollect);
            log.info("授权 信息数据监督科、主任、纪检监察一科权限");
            grantXinXiShuJuJianDuKe(modelInfos);
            log.info("工业品中心");
            List<ModelInfo> ckgz = modelInfos.stream().filter(modelInfo -> (modelInfo.getStatus() == 1 && modelInfo.getModelName().equals("出口管制实验室检测模型"))).collect(Collectors.toList());
            grantSpecialPeople(ckgz);
            transactionManager.commit(status);
        } catch (Exception e) {
            log.info(String.valueOf(e));
            transactionManager.rollback(status);
            e.printStackTrace();
        }
        log.info("结束");
        return new ReturnT<String>("执行成功");
    }


    private void grantSpecialPeople(List<ModelInfo> modelInfos) {
        // 查询信息数据监督科的人
        List<String> specialPeople = new ArrayList<>();
        specialPeople.add("5b903b2d937049feb13b03174d5daf50");
        List<SysUserModelCustoms> sysUserModelCustomsList = new ArrayList<>();
        modelInfos.forEach(modelInfo ->{
            specialPeople.forEach(user_id->{
                SysUserModelCustoms sysUserModelCustoms = new SysUserModelCustoms();
                sysUserModelCustoms.setUserId(user_id);
                sysUserModelCustoms.setCreateBy("system");
                sysUserModelCustoms.setModelId(modelInfo.getMenuId());
                sysUserModelCustoms.setCustomsCode("5300");
                sysUserModelCustomsList.add(sysUserModelCustoms);
            });
        });
        log.info("批量插入");
        sysUserModelCustomsServiceImpl.saveBatch(sysUserModelCustomsList);
    }


    private void grantPaiZhuZu(List<ModelInfo> issuedCollect) {

        List<DeptIdAndUserId> DeptIdAndName = userDeptMapper.selectUserIdByPaiZhuZu();


        // 根据 deptId 分组
        Map<String, List<DeptIdAndUserId>> groupedList = DeptIdAndName.stream().collect(Collectors.groupingBy(i -> i.getDeptId()));

        // 根据 deptId 批量 授权 关区
        groupedList.entrySet().forEach((entry)->{
            String deptId = entry.getKey();
            log.info(deptId);
            // 找出本关区的用户
            List<String> userIds = entry.getValue().stream()
                    .map(i->i.getUserId())
                    .collect(Collectors.toList());

            ArrayList<SysUserModelCustoms> sysUserModelCustomsList = new ArrayList<>();
            // 过滤出上线的模型
            userIds.forEach(user_id->{
                log.info("用户");
                log.info(user_id);
                issuedCollect.forEach(modelInfo->{
                    // 派驻组多个 todo 可以优化一下
                    if(deptCustomCode.get(deptId).indexOf(",") > -1){
                        String[] deptIds = deptCustomCode.get(deptId).split(",");
                        for (String id : deptIds) {
                            SysUserModelCustoms sysUserModelCustoms = new SysUserModelCustoms();
                            sysUserModelCustoms.setUserId(user_id);
                            sysUserModelCustoms.setCreateBy("system");
                            sysUserModelCustoms.setModelId(modelInfo.getMenuId());
                            sysUserModelCustoms.setCustomsCode(id);
                            sysUserModelCustomsList.add(sysUserModelCustoms);
                        }
                    }else{
                        SysUserModelCustoms sysUserModelCustoms = new SysUserModelCustoms();
                        sysUserModelCustoms.setUserId(user_id);
                        sysUserModelCustoms.setCreateBy("system");
                        sysUserModelCustoms.setModelId(modelInfo.getMenuId());
                        sysUserModelCustoms.setCustomsCode(deptCustomCode.get(deptId));
                        sysUserModelCustomsList.add(sysUserModelCustoms);
                    }
                });
            });
            //userDeptMapper.updateCustomCodeByUserId(deptCustomCode.get(deptId), userIds);
            // 批量插入
            log.info("批量插入");
            sysUserModelCustomsServiceImpl.saveBatch(sysUserModelCustomsList);
        });
    }

    private void grantXinXiShuJuJianDuKe(List<ModelInfo> modelInfos) {
        // 查询信息数据监督科的人
        List<String> xinXiShuJuJianDuKe= userDeptMapper.selectXinXiShuJuJianDuKe();
        xinXiShuJuJianDuKe.addAll(List.of(leaders));
        List<SysUserModelCustoms> sysUserModelCustomsList = new ArrayList<>();
        modelInfos.forEach(modelInfo ->{
            xinXiShuJuJianDuKe.forEach(user_id->{
                SysUserModelCustoms sysUserModelCustoms = new SysUserModelCustoms();
                sysUserModelCustoms.setUserId(user_id);
                sysUserModelCustoms.setCreateBy("system");
                sysUserModelCustoms.setModelId(modelInfo.getMenuId());
                sysUserModelCustoms.setCustomsCode("5300");
                sysUserModelCustomsList.add(sysUserModelCustoms);
            });
        });
        log.info("批量插入");
        sysUserModelCustomsServiceImpl.saveBatch(sysUserModelCustomsList);
    }

    private void grantPaiZhuKe(List<ModelInfo> modelInfos) {
        // 查询派驻监督一、二、三科
        List<DeptIdAndUserId> paiZhuKe = userDeptMapper.selectpaiZhuKe();
        log.info(String.valueOf(paiZhuKe));
        List<SysUserModelCustoms> sysUserModelCustomsList = new ArrayList<>();
        modelInfos.forEach(modelInfo ->{
            paiZhuKe.forEach(userDept->{
                Set<String> resultSet;
                switch (userDept.getDeptId()) {
                    // 7f5922558b6a4b6e810ee43ce8db960a	派驻监督管理一科
                    case "7f5922558b6a4b6e810ee43ce8db960a": {
                        resultSet = Arrays.stream(DeptCustomCodeConstant.jgYkDeptIds).collect(Collectors.toSet());
                        break;
                    }
                    // 6747b1285b47481285c99634b9830bb5	派驻监督管理二科
                    case "6747b1285b47481285c99634b9830bb5": {
                        resultSet = Arrays.stream(DeptCustomCodeConstant.jgEkDeptIds).collect(Collectors.toSet());
                        break;
                    }
                    // fd6eee2e8c8f4bea8da03fb8eab12b7a	派驻监督管理三科
                    case "fd6eee2e8c8f4bea8da03fb8eab12b7a": {
                        resultSet = Arrays.stream(DeptCustomCodeConstant.jgSkDeptIds).collect(Collectors.toSet());
                        break;
                    }
                    default: {
                        resultSet = new HashSet<>();
                    }
                }
                log.info(String.valueOf(resultSet));
                resultSet.forEach(i ->{
                    SysUserModelCustoms sysUserModelCustoms = new SysUserModelCustoms();
                    sysUserModelCustoms.setUserId(userDept.getUserId());
                    sysUserModelCustoms.setCreateBy("system");
                    sysUserModelCustoms.setModelId(modelInfo.getMenuId());
                    sysUserModelCustoms.setCustomsCode(i);
                    sysUserModelCustomsList.add(sysUserModelCustoms);
                });
            });
        });
        log.info("批量插入");
        sysUserModelCustomsServiceImpl.saveBatch(sysUserModelCustomsList);
    }


}
