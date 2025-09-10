package cn.szhg.machine.producer.infrastructure.mysql;

import cn.szhg.machine.producer.domain.entity.Keyword;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 关键字Mapper接口
 *
 * @author szdx Hollis
 */
@Mapper
public interface KeywordMapper {

    /**
     * 根据类型查询关键字列表
     *
     * @param type 关键字类型
     * @return 关键字列表
     */
    List<Keyword> selectByType(@Param("type") String type);

    /**
     * 查询所有关键字
     *
     * @return 所有关键字列表
     */
    List<Keyword> selectAll();

    /**
     * 插入关键字
     *
     * @param keyword 关键字对象
     * @return 影响行数
     */
    int insert(Keyword keyword);

    /**
     * 根据类型和关键字删除
     *
     * @param type     关键字类型
     * @param keywords 关键字内容
     * @return 影响行数
     */
    int deleteByTypeAndKeywords(@Param("type") String type, @Param("keywords") String keywords);

    /**
     * 检查关键字是否存在
     *
     * @param type     关键字类型
     * @param keywords 关键字内容
     * @return 存在的数量
     */
    int countByTypeAndKeywords(@Param("type") String type, @Param("keywords") String keywords);
}