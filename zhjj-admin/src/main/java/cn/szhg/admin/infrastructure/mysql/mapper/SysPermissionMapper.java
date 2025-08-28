package cn.szhg.admin.infrastructure.mysql.mapper;

import cn.szhg.admin.domain.entity.SysPermission;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 权限表 数据层
 */
@Mapper
public interface SysPermissionMapper extends BaseMapper<SysPermission> {

}