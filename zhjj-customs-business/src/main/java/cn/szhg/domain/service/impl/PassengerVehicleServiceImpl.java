package cn.szhg.domain.service.impl;


import cn.szhg.domain.service.PassengerVehicleService;
import cn.szhg.domain.entity.PassengerVehicle;
import cn.szhg.infrastructure.clickhouse.mapper.PassengerVehicleMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.List;

/**
 * 旅客车辆服务实现类
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class PassengerVehicleServiceImpl extends ServiceImpl<PassengerVehicleMapper, PassengerVehicle> implements PassengerVehicleService {
    
    /**
     * 应用启动时自动查询并打印所有旅客车辆数据
     */
   /* @PostConstruct
    public void printAllPassengerVehicles() {
        log.info("开始查询所有旅客车辆数据...");
        List<PassengerVehicle> vehicleList = this.list();
        
        if (vehicleList.isEmpty()) {
            log.info("未查询到任何旅客车辆数据");
            return;
        }
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        
        log.info("共查询到 {} 条旅客车辆数据", vehicleList.size());
        for (PassengerVehicle vehicle : vehicleList) {
            log.info("旅客车辆信息: 关联ID={}, 车牌号={}, 出入境标志={}, 通关时间={}, 车辆类型={}, 检查状态={}, 海关代码={}",
                    vehicle.getRelId(),
                    vehicle.getDomesticLisenceNo(),
                    "I".equals(vehicle.getIEFlag()) ? "入境" : ("E".equals(vehicle.getIEFlag()) ? "出境" : vehicle.getIEFlag()),
                    vehicle.getIETime() != null ? sdf.format(vehicle.getIETime()) : "无",
                    vehicle.getRelType(),
                    vehicle.getStatus() == 1 ? "已检查" : "未检查",
                    vehicle.getCustomsCode());
        }
        log.info("旅客车辆数据查询打印完成");
    }*/
} 