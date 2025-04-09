package cn.szhg.tduck.system.mapper;

import cn.szhg.tduck.system.entity.SysUserRoleEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 用户与角色关联表 数据层
 *
 * @author smalljop
 */
@Mapper
public interface SysUserRoleMapper extends BaseMapper<SysUserRoleEntity> {

    /**
     * 获取已删除的关系数据
     *
     * @param userId 用户id
     * @param roleId 角色id
     * @return 已删除的关系数据
     */
    SysUserRoleEntity getDelRelation(@Param("userId") String userId, @Param("roleId") String roleId);

}
