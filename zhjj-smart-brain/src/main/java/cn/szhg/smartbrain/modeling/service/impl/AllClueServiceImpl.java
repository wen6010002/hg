package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.smartbrain.request.TraceRequest;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.api.smartbrain.vo.AbnormalCluesVo;
import cn.szhg.smartbrain.largeScreen.infrastructure.mysql.mapper.ScreenCluesMapper;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.AllClueMapper;
import cn.szhg.smartbrain.modeling.service.AllClueService;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class AllClueServiceImpl extends ServiceImpl<AllClueMapper, AllCluesEntity> implements AllClueService {
    private final ScreenCluesMapper screenCluesMapper;


    @Override
    public Integer getAbnormalClueSumByTableName(String tableName, String customCode, TimeCondition timeCondition) {
        return baseMapper.getAbnormalClueSumByTableName(tableName, customCode, timeCondition);
    }

    @Override
    public Integer getCountClueByStatus(String customCode, String status, TimeCondition timeCondition) {
        return baseMapper.getCountClueByStatus(customCode, status, timeCondition);
    }

    @Override
    public List<AllClueInfo> getCustomClueList(TraceRequest request) {
        return baseMapper.getCustomClueList(request);
    }

    @Override
    public AbnormalCluesVo getAbnormalClueSumByCustoms(String customsCode) {
        List<String> tableNames = screenCluesMapper.getTableNames();

        Integer totalAllClues = 0;
        Integer totalProcessed = 0;
        Integer totalUnprocessed = 0;

        for (String tableName : tableNames) {
            List<AbnormalCluesVo> abnormalCluesVos = baseMapper.getCustomsClues(tableName, customsCode);
            if (abnormalCluesVos != null) {
                for (AbnormalCluesVo vo : abnormalCluesVos) {
                    if (vo != null) {
                        totalAllClues += (vo.getAllCluesCount() != null ? vo.getAllCluesCount() : 0);
                        totalProcessed += (vo.getProcessedCount() != null ? vo.getProcessedCount() : 0);
                        totalUnprocessed += (vo.getUnprocessedCount() != null ? vo.getUnprocessedCount() : 0);
                    }
                }
            }
        }

        AbnormalCluesVo resultVo = new AbnormalCluesVo();
        if (StringUtils.isEmpty(customsCode)){
            resultVo.setCustomsCode("5300");
        }else {
            resultVo.setCustomsCode(customsCode);
        }
        resultVo.setAllCluesCount(totalAllClues);
        resultVo.setProcessedCount(totalProcessed);
        resultVo.setUnprocessedCount(totalUnprocessed);

        return resultVo;
    }
}