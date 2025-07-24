package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.exportClues.ExportCluesDto;
import cn.szhg.smartbrain.modeling.entity.ModelInfo;
import cn.szhg.smartbrain.modeling.entity.check.CheckRecordAbnormalEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ModelInfoMapper;
import cn.szhg.smartbrain.modeling.service.ModelInfoService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModelInfoServiceImpl extends ServiceImpl<ModelInfoMapper, ModelInfo> implements ModelInfoService {

    private final ModelInfoMapper modelInfoMapper;
    @Override
    public List<ModelInfo> queryModelInfo() {
        return modelInfoMapper.selectList(new LambdaQueryWrapper<ModelInfo>()
                .ne(ModelInfo::getStatus, 2));
    }

    @Override
    public List<ModelInfo> queryAppointModelInfo(ExportCluesDto exportCluesDto) {
        return modelInfoMapper.queryAppointModelInfo(exportCluesDto);
    }
}
