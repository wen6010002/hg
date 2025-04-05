package cn.szhg.xxl.job.admin.infrastructure.mysql.mapper;

import cn.szhg.xxl.job.admin.VO.CustomsNameVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CustomsDao {
    List<CustomsNameVO> findFilter(@Param("username")String username, @Param("realname")String realname);
}
