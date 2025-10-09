package cn.szhg.machine.producer.service;

import cn.szhg.machine.producer.domain.entity.Keyword;
import cn.szhg.machine.producer.domain.request.PageQueryRequest;
import com.baomidou.mybatisplus.core.metadata.IPage;

public interface KeywordsService {



    /**
     * 根据类型查询分页信息
     *
     * @param request 过滤参数
     * @return Keyword
     */
    IPage<Keyword> getPage(PageQueryRequest request);



    /**
     * 添加关键字到MySQL数据库
     *
     * @param keywords 关键字
     * @param type 关键字类型
     * @param describe 说明
     * @return 是否添加成功
     */
    String addKeywordsByType(String keywords, String type,String describe);



    /**
     * 删除关键字
     *
     * @param id
     * @return 关键字传输对象
     */
    String delKeywords(String id);


    /**
     * 修改
     *
     * @param keyword 对象
     * @return 说明信息
     */
    String updateKeywords(Keyword keyword);


    /**
     * 获取高级认证企业信息
     *
     * @param name 企业经营单位名称
     * @return 关键字传输对象
     */
    Integer getCreditTrade(String name);


    /**
     * 获取高级认证企业信息
     *
     * @param name 企业经营单位名称
     * @return 关键字传输对象
     */
    Integer getCreditAgent(String name);



}
