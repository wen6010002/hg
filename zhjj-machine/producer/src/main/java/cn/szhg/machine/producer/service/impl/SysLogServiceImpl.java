package cn.szhg.machine.producer.service.impl;

import cn.szhg.machine.producer.domain.entity.SysLog;
import cn.szhg.machine.producer.domain.request.LogPageQueryRequest;
import cn.szhg.machine.producer.infrastructure.mysql.SysLogMapper;
import cn.szhg.machine.producer.service.SysLogService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 系统日志服务实现类
 *
 * @author szdx claude
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class SysLogServiceImpl extends ServiceImpl<SysLogMapper, SysLog> implements SysLogService {

    @Override
    public String addLog(SysLog sysLog) {
        try {
            if (sysLog == null) {
                log.warn("日志信息为空");
                return "日志信息不能为空";
            }
            int result = baseMapper.insert(sysLog);
            log.info("添加日志: result={}", result > 0);
            return result > 0 ? "添加成功" : "添加失败";
        } catch (Exception e) {
            log.error("添加日志失败", e);
            return "添加失败";
        }
    }

    @Override
    public IPage<SysLog> getPage(LogPageQueryRequest request) {
        try {
            Page<SysLog> page = new Page<>(request.getCurrentPage(), request.getPageSize());
            return baseMapper.selectPageWithUser(page, request);
        } catch (Exception e) {
            log.error("分页查询日志失败", e);
            return new Page<>();
        }
    }

}
