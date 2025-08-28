//package cn.szhg.tduck.system.mapper;
//
//import cn.szhg.tduck.system.entity.SysPostEntity;
//import com.baomidou.mybatisplus.core.mapper.BaseMapper;
//import org.apache.ibatis.annotations.Mapper;
//
//
//import java.util.List;
//
///**
// * 岗位信息 数据层
// *
// * @author smalljop
// */
//@Mapper
//public interface SysPostMapper extends BaseMapper<SysPostEntity> {
//
//
//    /***
//     * 检查名字是否存在
//     * @param postName 岗位名称
//     * @return 岗位
//     */
//    SysPostEntity checkPostNameUnique(String postName);
//
//    /**
//     * 检查code是否唯一
//     *
//     * @param postCode 岗位代码
//     * @return 岗位
//     */
//    SysPostEntity checkPostCodeUnique(String postCode);
//
//    /**
//     * 根据用户名称查询岗位列表
//     *
//     * @param username 用户名称
//     * @return 岗位列表
//     */
//    List<SysPostEntity> selectPostsByUsername(String username);
//}
