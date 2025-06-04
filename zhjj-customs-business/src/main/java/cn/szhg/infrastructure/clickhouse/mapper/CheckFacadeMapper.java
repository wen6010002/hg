package cn.szhg.infrastructure.clickhouse.mapper;



import cn.szhg.entity.HeadManifestExamEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface CheckFacadeMapper extends BaseMapper<HeadManifestExamEntity> {

    Integer selectPersonName();

}
