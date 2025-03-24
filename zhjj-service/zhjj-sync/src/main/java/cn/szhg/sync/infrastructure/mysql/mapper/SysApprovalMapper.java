package cn.szhg.sync.infrastructure.mysql.mapper;

import cn.szhg.sync.domain.entity.old.SysApproval;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author 30597
 * @description 针对表【sys_approval】的数据库操作Mapper
 * @createDate 2025-02-06 02:16:38
 * @Entity com.zkbh.santongyi.sync.entity.SysApproval
 */
public interface SysApprovalMapper extends BaseMapper<SysApproval> {

    Integer insertOrUpdateBatch(@Param("entities") List<SysApproval> entities);
}




