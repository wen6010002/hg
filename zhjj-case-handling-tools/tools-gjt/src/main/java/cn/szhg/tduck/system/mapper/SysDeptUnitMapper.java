//package cn.szhg.tduck.system.mapper;
//
//import cn.szhg.tduck.system.entity.SysDeptUnitEntity;
//import com.baomidou.mybatisplus.core.mapper.BaseMapper;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//
//import org.apache.ibatis.annotations.Mapper;
//import org.apache.ibatis.annotations.Param;
//
//import java.util.List;
//
///**
// * SysDeptUnitMapper 部门与单位权限的关系Mapper接口
// *
// * @author WuChaoRun
// * @createTime 2023/3/8 09:58:13
// */
//
//public interface SysDeptUnitMapper extends BaseMapper<SysDeptUnitEntity> {
//
//    /**
//     * 根据用户ID查询权限
//     *
//     * @param userId 用户ID
//     * @return 权限列表
//     */
//    List<String> selectUnitByUserId(String userId);
//
//    /**
//     * 分页查询权限
//     *
//     * @param page   分页
//     * @param entity 查询提交
//     * @return 部门与单位权限列表
//     */
//    List<SysDeptUnitEntity> pageQueryUnitByDeptId(Page<SysDeptUnitEntity> page, @Param("entity") SysDeptUnitEntity entity);
//}
