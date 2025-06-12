package cn.szhg.domain.service.impl;


import cn.szhg.domain.service.PassengerVehicleInfoService;
import cn.szhg.domain.entity.PassengerVehicleInfo;
import cn.szhg.infrastructure.clickhouse.mapper.PassengerVehicleInfoMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 旅客车辆信息服务实现类
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class PassengerVehicleInfoServiceImpl extends ServiceImpl<PassengerVehicleInfoMapper, PassengerVehicleInfo> implements PassengerVehicleInfoService {
    
    /**
     * 应用启动时自动查询并打印所有旅客车辆信息数据
     */
    /*@PostConstruct
    public void printAllPassengerVehicleInfos() {
        log.info("开始查询所有旅客车辆信息数据...");
        List<PassengerVehicleInfo> infoList = this.list();
        
        if (infoList.isEmpty()) {
            log.info("未查询到任何旅客车辆信息数据");
            return;
        }
        
        log.info("共查询到 {} 条旅客车辆信息数据", infoList.size());
        for (PassengerVehicleInfo info : infoList) {
            log.info("旅客车辆信息: 车辆来源={}, 车牌号={}, 车型={}, 车主姓名={}, 车主职业={}, 风险等级={}",
                    info.getVeFrom(),
                    info.getDomesticLisenceNo(),
                    info.getVeModel(),
                    info.getVeOwnerName(),
                    info.getVeOwnerCareer(),
                    info.getVeRisk());
        }
        log.info("旅客车辆信息数据查询打印完成");
    }*/
} 