package cn.szhg.sync.infrastructure.mysql.mapper;

import cn.szhg.sync.domain.entity.old.SysApproval;
import cn.szhg.sync.domain.entity.old.SysUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author 30597
* @description 针对表【sys_user】的数据库操作Mapper
* @createDate 2025-02-06 02:17:39
* @Entity com.zkbh.santongyi.sync.entity.SysUser
*/
public interface SysUserMapper extends BaseMapper<SysUser> {

    Integer insertOrUpdateBatch(@Param("entities") List<SysUser> entities);

    List<SysApproval> selectAsApprovals();
}




