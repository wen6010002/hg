package cn.szhg.machine.producer.service;

import cn.szhg.machine.producer.domain.entity.KeywordDTO;

import java.util.List;
import java.util.Set;

public interface KeywordsService {

    Boolean addKeywords(String keywords);

    Boolean delKeywords(String keywords);

    Set<String> getKeywords();
    
    Set<String> getKeywordsByType(String type);
    
    Boolean addKeywordsByType(String keywords, String type);
    
    Boolean delKeywordsByType(String keywords, String type);
    
    /**
     * 从MySQL数据库根据类型查询关键字
     * 返回包含type和keywords字段的对象
     *
     * @param type 关键字类型
     * @return 关键字传输对象
     */
    KeywordDTO getKeywordsDTOByType(String type);
    
    /**
     * 获取所有类型的关键字
     * 返回包含type和keywords字段的对象列表
     *
     * @return 关键字传输对象列表
     */
    List<KeywordDTO> getAllKeywordsDTO();
}
