package cn.szhg.domain.service.impl;


import cn.szhg.domain.service.PassengerIeUniqueService;
import cn.szhg.domain.entity.PassengerIeUnique;
import cn.szhg.infrastructure.clickhouse.mapper.PassengerIeUniqueMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.List;

/**
 * 旅客出入境唯一性服务实现类
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class PassengerIeUniqueServiceImpl extends ServiceImpl<PassengerIeUniqueMapper, PassengerIeUnique> implements PassengerIeUniqueService {
    
    /**
     * 应用启动时自动查询并打印所有旅客出入境唯一性数据
     */
    /*@PostConstruct
    public void printAllPassengerIeUniques() {
        log.info("开始查询所有旅客出入境唯一性数据...");
        List<PassengerIeUnique> passengerList = this.list();
        
        if (passengerList.isEmpty()) {
            log.info("未查询到任何旅客出入境唯一性数据");
            return;
        }
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        
        log.info("共查询到 {} 条旅客出入境唯一性数据", passengerList.size());
        for (PassengerIeUnique passenger : passengerList) {
            log.info("旅客出入境信息: ID={}, 姓名={}, 证件号码={}, 证件类型={}, 通关时间={}, 出入境标志={}, 海关名称={}",
                    passenger.getId(),
                    passenger.getPassName(),
                    passenger.getCertNo(),
                    passenger.getCertType(),
                    passenger.getPassTime() != null ? sdf.format(passenger.getPassTime()) : "无",
                    "I".equals(passenger.getIEFlag()) ? "入境" : ("E".equals(passenger.getIEFlag()) ? "出境" : passenger.getIEFlag()),
                    passenger.getCustomsName());
        }
        log.info("旅客出入境唯一性数据查询打印完成");
    }*/
} 