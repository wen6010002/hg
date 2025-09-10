package cn.szhg.machine.producer.infrastructure.clickhouse;

import cn.szhg.machine.producer.domain.entity.HeadManifestExam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface HeadManifestExamMapper extends BaseMapper<HeadManifestExam> {

    Integer selectTradeNameCredit(String tradeName);


}
