//package cn.szhg.tduck.system.service.impl;
//
//import cn.szhg.tduck.system.entity.SysDeptUnitEntity;
//import cn.szhg.tduck.system.service.SysDeptUnitService;
//import com.baomidou.mybatisplus.core.conditions.Wrapper;
//import com.baomidou.mybatisplus.core.mapper.BaseMapper;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//
//import org.springframework.stereotype.Service;
//
//import java.util.Collection;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//import java.util.function.Function;
//
///**
// * SysDeptUnitServiceImpl
// *
// * @author WuChaoRun
// * @createTime 2023/3/8 10:00:00
// */
//@Service
//public abstract class SysDeptUnitServiceImpl  implements SysDeptUnitService {
//
//    /**
//     * 根据用户ID查询权限
//     *
//     * @param userId 用户ID
//     * @return 权限列表
//     */
////    @Override
////    public List<String> selectUnitByUserId(String userId) {
////        return baseMapper.selectUnitByUserId(userId);
////    }
//
//
//    @Override
//    public List<String> selectUnitByUserId(String userId) {
//        return List.of();
//    }
//
//    /**
//     * 分页查询权限
//     *
//     * @param page   分页
//     * @param entity 查询提交
//     * @return 部门与单位权限列表
//     */
////    @Override
////    public Page<SysDeptUnitEntity> pageQueryUnitByDeptId(Page<SysDeptUnitEntity> page, SysDeptUnitEntity entity) {
////        return page.setRecords(baseMapper.pageQueryUnitByDeptId(page, entity));
////    }
//
//
//    public Page<SysDeptUnitEntity> pageQueryUnitByDeptId(Page<SysDeptUnitEntity> page, SysDeptUnitEntity entity) {
//        return null;
//    }
//
//
//}
