//package cn.szhg.tduck.system.service.impl;
//
//import cn.szhg.tduck.system.entity.SysGroupEntity;
//import cn.szhg.tduck.system.mapper.SysGroupMapper;
//import cn.szhg.tduck.system.service.SysGroupService;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//
//
///**
// * 用户组 业务层处理
// *
// * @author wcr
// */
//@Slf4j
//@Service
//public class SysGroupServiceImpl extends ServiceImpl<SysGroupMapper, SysGroupEntity> implements SysGroupService {
//
//    /**
//     * 分页查询
//     *
//     * @param page  分页
//     * @param group 查询条件
//     * @return 分页结果
//     */
//    @Override
//    public Page<SysGroupEntity> queryPage(Page<SysGroupEntity> page, SysGroupEntity group) {
//        return baseMapper.queryPage(page, group);
//    }
//
//}
