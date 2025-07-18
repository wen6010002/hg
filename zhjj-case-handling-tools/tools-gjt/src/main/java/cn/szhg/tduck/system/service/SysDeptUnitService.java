//package cn.szhg.tduck.system.service;
//
//import cn.szhg.tduck.system.entity.SysDeptUnitEntity;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.baomidou.mybatisplus.extension.service.IService;
//
//
//import java.util.List;
//
///**
// * SysXsxcCustomService
// *
// * @author WuChaoRun
// * @createTime 2023/3/8 09:59:29
// */
//public interface SysDeptUnitService extends IService<SysDeptUnitEntity> {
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
//    Page<SysDeptUnitEntity> pageQueryUnitByDeptId(Page<SysDeptUnitEntity> page, SysDeptUnitEntity entity);
//}
