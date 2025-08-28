package cn.szhg.machine.consumer.domain.service.impl;

import cn.szhg.machine.consumer.domain.entity.EntryData;
import cn.szhg.machine.consumer.domain.service.EntryDataService;
import cn.szhg.machine.consumer.infrastructure.mysql.EntryDataMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * Description
 *
 * @author 30597
 * @since 2025-05-20 13:04
 */
@Service
public class EntryDataServiceImpl extends ServiceImpl<EntryDataMapper, EntryData> implements EntryDataService {

}
