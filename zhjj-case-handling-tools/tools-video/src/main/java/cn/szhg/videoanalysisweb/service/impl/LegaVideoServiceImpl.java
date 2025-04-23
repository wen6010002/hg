package cn.szhg.videoanalysisweb.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.szhg.videoanalysisweb.domain.entity.LegaVideoEntity;
import cn.szhg.videoanalysisweb.infrastructure.mysql.mapper.LegaVideoMapper;
import cn.szhg.videoanalysisweb.service.LegaVideoService;
import org.springframework.stereotype.Service;

@Service
public class LegaVideoServiceImpl extends ServiceImpl<LegaVideoMapper, LegaVideoEntity> implements LegaVideoService {

}
