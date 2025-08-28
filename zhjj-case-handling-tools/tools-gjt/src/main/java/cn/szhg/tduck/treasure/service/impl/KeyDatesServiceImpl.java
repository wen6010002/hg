package cn.szhg.tduck.treasure.service.impl;

import cn.szhg.tduck.treasure.entity.KeyDatesEntity;
import cn.szhg.tduck.treasure.mapper.KeyDatesMapper;
import cn.szhg.tduck.treasure.service.KeyDatesService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 关纪通-重点日期(KeyDates)表服务实现类
 */

@Slf4j
@Service
public class KeyDatesServiceImpl extends ServiceImpl<KeyDatesMapper, KeyDatesEntity> implements KeyDatesService {
}
