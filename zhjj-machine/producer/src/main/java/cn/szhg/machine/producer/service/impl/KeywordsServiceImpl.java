package cn.szhg.machine.producer.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.szhg.api.customsbusiness.service.MachineFacadeService;
import cn.szhg.machine.producer.domain.entity.Keyword;
import cn.szhg.machine.producer.domain.request.PageQueryRequest;
import cn.szhg.machine.producer.infrastructure.mysql.KeywordMapper;
import cn.szhg.machine.producer.service.KeywordsService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KeywordsServiceImpl extends ServiceImpl<KeywordMapper, Keyword> implements KeywordsService {


    @Autowired
    private MachineFacadeService machineFacadeService;

    @Override
    public IPage<Keyword> getPage(PageQueryRequest request) {
        try {
            LambdaQueryWrapper<Keyword> wrapper = new LambdaQueryWrapper<>();
            wrapper
                    .eq(StrUtil.isNotBlank(request.getType()),Keyword::getType,request.getType())
                    .like(StrUtil.isNotBlank(request.getDescribes()),Keyword::getDescribes, request.getDescribes())
                    .like(StrUtil.isNotBlank(request.getKeywords()),Keyword::getKeywords, request.getKeywords())
                    .orderBy(Boolean.TRUE,Boolean.TRUE,Keyword::getType);
            return baseMapper.selectPage(new Page<>(request.getCurrentPage(),request.getPageSize()), wrapper);
        } catch (Exception e) {
            return new Page<Keyword>();
        }
    }


    @Override
    public String addKeywordsByType(String keywords, String type,String describe) {
        try {
            // 检查是否已存在
            if (baseMapper.countByTypeAndKeywords(type, keywords) > 0) {
                log.warn("关键字已存在: type={}, keywords={}", type, keywords);
                return "关键字已存在";
            }
            // 插入到MySQL数据库
            Keyword keyword = new Keyword();
            keyword.setType(type);
            keyword.setKeywords(keywords);
            keyword.setDescribes(describe);
            int result = baseMapper.insert(keyword);
            log.info("添加关键字到数据库: type={}, keywords={}, result={}", type, keywords, result > 0);
            return result > 0?"添加成功":"添加失败";
        } catch (Exception e) {
            log.error("添加关键字失败: type={}, keywords={}", type, keywords, e);
            return "添加失败";
        }
    }



    @Override
    public String delKeywords(String id) {
        try {
            int result = baseMapper.deleteById(id);
            return result > 0?"删除成功":"删除失败";
        } catch (Exception e) {
            return "删除失败";
        }
    }

    @Override
    public String updateKeywords(Keyword keyword) {
        try {
            int i = baseMapper.updateById(keyword);
            return i > 0?"修改成功":"修改失败";
        } catch (Exception e) {
            return "修改失败";
        }
    }


    @Override
    public Integer getCreditTrade(String name) {
        return machineFacadeService.getTradeNameCredit( name).getData();
    }


    @Override
    public Integer getCreditAgent(String name) {
        return machineFacadeService.getAgentNameCredit( name).getData();
    }

}
