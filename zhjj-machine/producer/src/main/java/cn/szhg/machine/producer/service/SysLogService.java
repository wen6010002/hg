package cn.szhg.machine.producer.service;

import cn.szhg.machine.producer.domain.entity.SysLog;
import cn.szhg.machine.producer.domain.request.LogPageQueryRequest;
import com.baomidou.mybatisplus.core.metadata.IPage;

/**
 * 系统日志服务接口
 *
 * @author szdx claude
 */
public interface SysLogService {

    /**
     * 添加日志
     *
     * @param sysLog 日志信息
     * @return 是否添加成功
     */
    String addLog(SysLog sysLog);

    /**
     * 分页查询日志
     *
     * @param request 查询参数
     * @return 分页结果
     */
    IPage<SysLog> getPage(LogPageQueryRequest request);

}
