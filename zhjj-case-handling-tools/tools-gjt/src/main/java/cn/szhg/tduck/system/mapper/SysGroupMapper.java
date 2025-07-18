//package cn.szhg.tduck.system.mapper;
//
//import cn.szhg.tduck.system.entity.SysGroupEntity;
//import com.baomidou.mybatisplus.core.mapper.BaseMapper;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//
//import org.apache.ibatis.annotations.Mapper;
//import org.apache.ibatis.annotations.Param;
//
///**
// * 用户组 数据层
// *
// * @author wcr
// */
//
//public interface SysGroupMapper extends BaseMapper<SysGroupEntity> {
//
//    /**
//     * 分页查询
//     *
//     * @param page  分页
//     * @param group 查询条件
//     * @return 分页结果
//     */
//    Page<SysGroupEntity> queryPage(Page<SysGroupEntity> page, @Param("group") SysGroupEntity group);
//
//}
