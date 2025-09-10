package cn.szhg.machine.producer.service.impl;

import cn.szhg.machine.producer.constant.MachineConstant;
import cn.szhg.machine.producer.domain.entity.Keyword;
import cn.szhg.machine.producer.domain.entity.KeywordDTO;
import cn.szhg.machine.producer.infrastructure.mysql.KeywordMapper;
import cn.szhg.machine.producer.service.KeywordsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RSet;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class KeywordsServiceImpl implements KeywordsService {

    @Autowired
    private RedissonClient redissonClient;
    
    @Autowired
    private KeywordMapper keywordMapper;


    @Override
    public Boolean addKeywords(String keywords) {
        // 在redis的 set中添加值
        RSet<String> redisSet = redissonClient.getSet(MachineConstant.MACHINE_KEY);
        return redisSet.add(keywords);
    }

    @Override
    public Boolean delKeywords(String keywords) {
        RSet<String> redisSet = redissonClient.getSet(MachineConstant.MACHINE_KEY);
        return redisSet.remove(keywords);
    }

    @Override
    public Set<String> getKeywords() {
        RSet<String> redisSet = redissonClient.getSet(MachineConstant.MACHINE_KEY);
        return redisSet;
    }
    
    @Override
    public Set<String> getKeywordsByType(String type) {
        String redisKey = getRedisKeyByType(type);
        RSet<String> redisSet = redissonClient.getSet(redisKey);
        return redisSet.readAll();
    }
    
    @Override
    public Boolean addKeywordsByType(String keywords, String type) {
        try {
            // 检查是否已存在
            if (keywordMapper.countByTypeAndKeywords(type, keywords) > 0) {
                log.warn("关键字已存在: type={}, keywords={}", type, keywords);
                return false;
            }
            
            // 插入到MySQL数据库
            Keyword keyword = new Keyword();
            keyword.setType(type);
            keyword.setKeywords(keywords);
            keyword.setCreateTime(java.time.LocalDateTime.now());
            keyword.setUpdateTime(java.time.LocalDateTime.now());
            
            int result = keywordMapper.insert(keyword);
            log.info("添加关键字到数据库: type={}, keywords={}, result={}", type, keywords, result > 0);
            return result > 0;
        } catch (Exception e) {
            log.error("添加关键字失败: type={}, keywords={}", type, keywords, e);
            return false;
        }
    }
    
    @Override
    public Boolean delKeywordsByType(String keywords, String type) {
        try {
            int result = keywordMapper.deleteByTypeAndKeywords(type, keywords);
            log.info("从数据库删除关键字: type={}, keywords={}, result={}", type, keywords, result > 0);
            return result > 0;
        } catch (Exception e) {
            log.error("删除关键字失败: type={}, keywords={}", type, keywords, e);
            return false;
        }
    }
    
    @Override
    public KeywordDTO getKeywordsDTOByType(String type) {
        try {
            List<Keyword> keywordList = keywordMapper.selectByType(type);
            List<String> keywords = keywordList.stream()
                    .map(Keyword::getKeywords)
                    .collect(Collectors.toList());
            
            log.info("从数据库查询关键字: type={}, count={}", type, keywords.size());
            return new KeywordDTO(type, keywords);
        } catch (Exception e) {
            log.error("查询关键字失败: type={}", type, e);
            return new KeywordDTO(type, new ArrayList<>());
        }
    }
    
    @Override
    public List<KeywordDTO> getAllKeywordsDTO() {
        try {
            List<Keyword> allKeywords = keywordMapper.selectAll();
            
            // 按类型分组
            Map<String, List<String>> groupedKeywords = allKeywords.stream()
                    .collect(Collectors.groupingBy(
                            Keyword::getType,
                            Collectors.mapping(Keyword::getKeywords, Collectors.toList())
                    ));
            
            // 转换为DTO列表
            List<KeywordDTO> result = groupedKeywords.entrySet().stream()
                    .map(entry -> new KeywordDTO(entry.getKey(), entry.getValue()))
                    .collect(Collectors.toList());
            
            log.info("从数据库查询所有关键字: 总数={}, 类型数={}", allKeywords.size(), result.size());
            return result;
        } catch (Exception e) {
            log.error("查询所有关键字失败", e);
            return new ArrayList<>();
        }
    }
    
    private String getRedisKeyByType(String type) {
        switch (type.toLowerCase()) {
            case "cheat":
                return MachineConstant.CHEAT_KEYWORDS_KEY;
            case "country":
                return MachineConstant.COUNTRY_KEYWORDS_KEY;
            case "remarks":
                return MachineConstant.REMARKS_KEYWORDS_KEY;
            default:
                throw new IllegalArgumentException("不支持的关键字类型: " + type);
        }
    }
}
