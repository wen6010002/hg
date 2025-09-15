package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.entity.ModelInfo;
import cn.szhg.admin.infrastructure.mysql.mapper.ModelInfoMapper;
import cn.szhg.admin.domain.service.ModelInfoService;
import cn.szhg.api.admin.response.data.ModelInfoWithMenuId;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModelInfoServiceImpl extends ServiceImpl<ModelInfoMapper, ModelInfo> implements ModelInfoService {


    @Override
    public List<ModelInfoWithMenuId> selectModelInfoWithMenuId() {
        return baseMapper.selectModelInfoWithMenuId();
    }

    @Override
    public List<String> getModelTableNameList() {
        return baseMapper.getModelTableNameList();
    }
}
