package cn.szhg.machine.infrastructure.clickhouse;

import cn.szhg.machine.domain.entity.HeadManifestExam;
import cn.szhg.machine.domain.entity.HeadManifestExamQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface HeadManifestExamMapper {

    List<HeadManifestExam> selectListByIds(List<String> entryIds);
//
    Integer count(@Param("query")HeadManifestExamQuery query);

    List<HeadManifestExam> selectList(Integer offset,Integer size,@Param("query") HeadManifestExamQuery query);
}
