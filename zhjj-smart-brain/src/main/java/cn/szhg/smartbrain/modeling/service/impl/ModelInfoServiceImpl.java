package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.entity.ModelInfo;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ModelInfoMapper;
import cn.szhg.smartbrain.modeling.service.ModelInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class ModelInfoServiceImpl extends ServiceImpl<ModelInfoMapper, ModelInfo> implements ModelInfoService {
}
