//package cn.szhg.tduck.system.service.impl;
//
//import cn.szhg.tduck.system.entity.SysDeptUnitEntity;
//import cn.szhg.tduck.system.mapper.SysDeptUnitMapper;
//import cn.szhg.tduck.system.service.SysDeptUnitService;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
///**
// * SysDeptUnitServiceImpl
// *
// * @author WuChaoRun
// * @createTime 2023/3/8 10:00:00
// */
//@Service
//public class SysDeptUnitServiceImpl extends ServiceImpl<SysDeptUnitMapper, SysDeptUnitEntity> implements SysDeptUnitService {
//
//    /**
//     * 根据用户ID查询权限
//     *
//     * @param userId 用户ID
//     * @return 权限列表
//     */
//    @Override
//    public List<String> selectUnitByUserId(String userId) {
//        return baseMapper.selectUnitByUserId(userId);
//    }
//
//    /**
//     * 分页查询权限
//     *
//     * @param page   分页
//     * @param entity 查询提交
//     * @return 部门与单位权限列表
//     */
//    @Override
//    public Page<SysDeptUnitEntity> pageQueryUnitByDeptId(Page<SysDeptUnitEntity> page, SysDeptUnitEntity entity) {
//        return page.setRecords(baseMapper.pageQueryUnitByDeptId(page, entity));
//    }
//}
