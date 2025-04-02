//package cn.szhg.tduck.system.service.impl;
//
//
//import cn.hutool.core.util.ObjectUtil;
//import cn.szhg.tduck.system.entity.SysPostEntity;
//import cn.szhg.tduck.system.service.SysPostService;
//import com.baomidou.mybatisplus.core.toolkit.Wrappers;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
///**
// * 岗位信息 服务层处理
// *
// * @author smalljop
// */
//@Service
//@RequiredArgsConstructor
//public  abstract class SysPostServiceImpl  implements SysPostService {
////    private final SysPostMapper postMapper;
////    private final SysUserPostMapper userPostMapper;
////
////    /**
////     * 校验岗位名称是否唯一
////     *
////     * @param post 岗位信息
////     * @return 结果
////     */
////    @Override
////    public String checkPostNameUnique(SysPostEntity post) {
////        String postId = ObjectUtil.isNull(post.getId()) ? "-1L" : post.getId();
////        SysPostEntity info = postMapper.checkPostNameUnique(post.getPostName());
////        if (ObjectUtil.isNotNull(info) && ObjectUtil.notEqual(info.getId(), postId)) {
////            return UserConstants.NOT_UNIQUE;
////        }
////        return UserConstants.UNIQUE;
////    }
////
////    /**
////     * 校验岗位编码是否唯一
////     *
////     * @param post 岗位信息
////     * @return 结果
////     */
////    @Override
////    public String checkPostCodeUnique(SysPostEntity post) {
////        String postId = ObjectUtil.isNull(post.getId()) ? "-1L" : post.getId();
////        SysPostEntity info = postMapper.checkPostCodeUnique(post.getPostCode());
////        if (ObjectUtil.isNotNull(info) && ObjectUtil.notEqual(info.getId(), postId)) {
////            return UserConstants.NOT_UNIQUE;
////        }
////        return UserConstants.UNIQUE;
////    }
////
////    /**
////     * 通过岗位ID查询岗位使用数量
////     *
////     * @param postId 岗位ID
////     * @return 结果
////     */
////    @Override
////    public Long countUserPostById(String postId) {
////        return userPostMapper.selectCount(Wrappers.<SysUserPostEntity>lambdaQuery().eq(SysUserPostEntity::getPostId, postId));
////    }
////
////    /**
////     * 批量删除岗位信息
////     *
////     * @param postIds 需要删除的岗位ID
////     * @return 结果
////     * @throws Exception 异常
////     */
////    @Override
////    public int deletePostByIds(List<String> postIds) {
////        for (String postId : postIds) {
////            SysPostEntity post = this.getById(postId);
////            if (countUserPostById(postId) > 0) {
////                throw new BaseException(String.format("%1$s已分配,不能删除", post.getPostName()));
////            }
////        }
////        return postMapper.deleteBatchIds(postIds);
////    }
//
//
//    @Override
//    public String checkPostNameUnique(SysPostEntity post) {
//        return "";
//    }
//
//    @Override
//    public String checkPostCodeUnique(SysPostEntity post) {
//        return "";
//    }
//
//    @Override
//    public Long countUserPostById(String postId) {
//        return 0L;
//    }
//
//    @Override
//    public int deletePostByIds(List<String> postIds) {
//        return 0;
//    }
//}
