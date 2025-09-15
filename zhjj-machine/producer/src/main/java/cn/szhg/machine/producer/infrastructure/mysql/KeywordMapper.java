package cn.szhg.machine.producer.infrastructure.mysql;

import cn.szhg.machine.producer.domain.entity.Keyword;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 关键字Mapper接口
 *
 * @author szdx Hollis
 */
@Mapper
public interface KeywordMapper extends BaseMapper<Keyword> {



    /**
     * 检查关键字是否存在
     *
     * @param type     关键字类型
     * @param keywords 关键字内容
     * @return 存在的数量
     */
    int countByTypeAndKeywords(@Param("type") String type, @Param("keywords") String keywords);
}
