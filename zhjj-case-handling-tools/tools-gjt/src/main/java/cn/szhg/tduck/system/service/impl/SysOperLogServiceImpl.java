//package cn.szhg.tduck.system.service.impl;
//
//import cn.szhg.tduck.framework.ip_address.util.AddressUtils;
//import cn.szhg.tduck.framework.oplog.event.OperLogEvent;
//import cn.szhg.tduck.system.entity.SysOperLogEntity;
//import cn.szhg.tduck.system.mapper.SysOperLogMapper;
//import cn.szhg.tduck.system.service.SysOperLogService;
//import cn.szhg.tduck.system.vo.SystemEntityConvert;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.context.event.EventListener;
//import org.springframework.scheduling.annotation.Async;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//
///**
// * 操作日志 服务层处理
// *
// * @author smalljop
// */
//@Service
//@RequiredArgsConstructor
//public class SysOperLogServiceImpl extends ServiceImpl<SysOperLogMapper, SysOperLogEntity> implements SysOperLogService {
//
//    /**
//     * 操作日志记录
//     *
//     * @param operLogEvent 操作日志事件
//     */
//    @Async
//    @EventListener
//    public void recordOper(OperLogEvent operLogEvent) {
//        SysOperLogEntity operLog = SystemEntityConvert.INSTANCE.convertSysOprLog(operLogEvent);
//        // 远程查询操作地点
//        operLog.setOperLocation(AddressUtils.getRealAddressByIP(operLog.getOperIp()));
//        operLog.setOperTime(LocalDateTime.now());
//        save(operLog);
//    }
//
//    @Override
//    public void cleanOperLog() {
//        baseMapper.cleanOperLog();
//    }
//
//}
