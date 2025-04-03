//package cn.szhg.tduck.system.service.impl;
//
//import cn.szhg.tduck.system.entity.SysOperLogEntity;
//import cn.szhg.tduck.system.service.SysOperLogService;
//import com.baomidou.mybatisplus.core.conditions.Wrapper;
//import com.baomidou.mybatisplus.core.mapper.BaseMapper;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.context.event.EventListener;
//import org.springframework.scheduling.annotation.Async;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.Collection;
//import java.util.Map;
//import java.util.Optional;
//import java.util.function.Function;
//
///**
// * 操作日志 服务层处理
// *
// * @author smalljop
// */
//@Service
//@RequiredArgsConstructor
//public abstract class SysOperLogServiceImpl  implements SysOperLogService {
//
////    /**
////     * 操作日志记录
////     *
////     * @param operLogEvent 操作日志事件
////     */
////    @Async
////    @EventListener
////    public void recordOper(OperLogEvent operLogEvent) {
////        SysOperLogEntity operLog = SystemEntityConvert.INSTANCE.convertSysOprLog(operLogEvent);
////        // 远程查询操作地点
////        operLog.setOperLocation(AddressUtils.getRealAddressByIP(operLog.getOperIp()));
////        operLog.setOperTime(LocalDateTime.now());
////        save(operLog);
////    }
////
////    @Override
////    public void cleanOperLog() {
////        baseMapper.cleanOperLog();
////    }
//
//
//    @Override
//    public void cleanOperLog() {
//
//    }
//
//
//
//    @Override
//    public BaseMapper<SysOperLogEntity> getBaseMapper() {
//        return null;
//    }
//
//    @Override
//    public Class<SysOperLogEntity> getEntityClass() {
//        return null;
//    }
//}
