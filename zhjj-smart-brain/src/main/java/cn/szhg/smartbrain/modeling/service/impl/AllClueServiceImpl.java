package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.AllClueMapper;
import cn.szhg.smartbrain.modeling.service.AllClueService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class AllClueServiceImpl extends ServiceImpl<AllClueMapper, AllCluesEntity> implements AllClueService {

    @Override
    public Integer getAbnormalClueSumByTableName(String tableName, String customCode, TimeCondition timeCondition) {
        return baseMapper.getAbnormalClueSumByTableName(tableName, customCode, timeCondition);
    }

    @Override
    public Integer getCountClueByStatus(String customCode, String status, TimeCondition timeCondition) {
        return baseMapper.getCountClueByStatus(customCode, status, timeCondition);
    }

    @Override
    public List<AllClueInfo> getCustomClueList(String customCode, TimeCondition timeCondition) {
        return baseMapper.getCustomClueList(customCode, timeCondition);
    }
}