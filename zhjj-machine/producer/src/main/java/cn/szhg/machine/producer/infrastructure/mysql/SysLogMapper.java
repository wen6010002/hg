package cn.szhg.machine.producer.infrastructure.mysql;

import cn.szhg.machine.producer.domain.entity.SysLog;
import cn.szhg.machine.producer.domain.request.LogPageQueryRequest;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 系统日志Mapper接口
 *
 * @author szdx Hollis
 */
@Mapper
public interface SysLogMapper extends BaseMapper<SysLog> {

    /**
     * 分页查询日志（关联用户表）
     *
     * @param page    分页对象
     * @param request 查询条件
     * @return 分页结果
     */
    IPage<SysLog> selectPageWithUser(Page<SysLog> page, @Param("request") LogPageQueryRequest request);

}
