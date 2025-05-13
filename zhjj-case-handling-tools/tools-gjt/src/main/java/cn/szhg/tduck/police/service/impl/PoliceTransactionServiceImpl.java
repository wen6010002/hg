package cn.szhg.tduck.police.service.impl;

import cn.szhg.tduck.police.entity.PeopleCensusEntity;
import cn.szhg.tduck.police.mapper.PoliceCenusMapper;
import cn.szhg.tduck.police.service.PoliceTransactionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class PoliceTransactionServiceImpl extends ServiceImpl<PoliceCenusMapper, PeopleCensusEntity> implements PoliceTransactionService {
    @Override
    public List<PeopleCensusEntity> selectByFileId(String id) {
        return baseMapper.selectByFileId(id);
    }
}
