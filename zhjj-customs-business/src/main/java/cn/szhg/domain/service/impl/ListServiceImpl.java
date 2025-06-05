package cn.szhg.domain.service.impl;


import cn.szhg.domain.service.ListService;
import cn.szhg.domain.entity.List;
import cn.szhg.infrastructure.clickhouse.mapper.ListMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 * 报关单表体服务实现类
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class ListServiceImpl extends ServiceImpl<ListMapper, List> implements ListService {
    
    /**
     * 应用启动时自动查询并打印所有报关单表体数据
     */
    /*@PostConstruct
    public void printAllLists() {
        log.info("开始查询所有报关单表体数据...");
        java.util.List<List> lists = this.list();
        
        if (lists.isEmpty()) {
            log.info("未查询到任何报关单表体数据");
            return;
        }
        
        log.info("共查询到 {} 条报关单表体数据", lists.size());
        for (List list : lists) {
            log.info("报关单表体信息: 单号={}, 项号={}, 商品编码={}, 商品名称={}, 规格型号={}, 申报单价={}, 申报总价={}",
                    list.getEntryId(),
                    list.getGNo(),
                    list.getCodeTs(),
                    list.getGName(),
                    list.getGModel(),
                    list.getDeclPrice(),
                    list.getDeclTotal());
        }
        log.info("报关单表体数据查询打印完成");
    }*/
} 