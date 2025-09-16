package cn.szhg.admin.infrastructure.mysql.mapper;

import cn.szhg.admin.domain.entity.SysUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
* @author 30597
* @description 针对表【sys_user】的数据库操作Mapper
* @createDate 2025-04-14 10:40:29
* @Entity cn.szhg.admin.domain.po.SysUser
*/
public interface SysUserMapper extends BaseMapper<SysUser> {

    List<Map<String, String>> getUserInfo(@Param("customCode") String customCode, @Param("modelCode") String modelCode);

    Long getCoveredPeopleNumber();
}




