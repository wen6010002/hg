//package cn.szhg.tduck.system.service.impl;
//
//import cn.hutool.core.collection.CollUtil;
//import cn.szhg.tduck.system.entity.SysDeptPostEntity;
//import cn.szhg.tduck.system.entity.SysUserEntity;
//import cn.szhg.tduck.system.mapper.SysDeptPostMapper;
//import cn.szhg.tduck.system.service.SysDeptPostService;
//import cn.szhg.tduck.system.vo.SysDeptPostVO;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
///**
// * 部门岗位关系Service业务层处理
// *
// * @author tduck-gen
// * @date 2022-06-06 16:25:10
// */
//@Service
//public class SysDeptPostServiceImpl extends ServiceImpl<SysDeptPostMapper, SysDeptPostEntity> implements SysDeptPostService {
//
//
//    @Override
//    public Page<SysDeptPostVO> page(Page<SysDeptPostVO> page, SysDeptPostEntity deptPost) {
//        return baseMapper.selectDeptPostPage(page, deptPost);
//    }
//
//    @Override
//    public List<String> getPostListByUserId(String userId) {
//        return baseMapper.selectPostListByUserId(userId);
//    }
//
//    @Override
//    public List<String> getDeptPostListByUserId(String userId) {
//        return baseMapper.selectDeptPostListByUserId(userId);
//    }
//
//    @Override
//    public SysUserEntity getDeptLeader(String deptId) {
//        // 如果存在多个主管,取第一个
//        List<SysUserEntity> userEntityList = baseMapper.selectDeptLeader(deptId);
//        return CollUtil.getFirst(userEntityList);
//    }
//
//    @Override
//    public List<SysUserEntity> getPostUserList(List<String> postIds) {
//        return baseMapper.selectPostUserList(postIds);
//    }
//}
