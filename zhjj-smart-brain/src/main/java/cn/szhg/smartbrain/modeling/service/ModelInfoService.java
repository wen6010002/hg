package cn.szhg.smartbrain.modeling.service;

import cn.szhg.smartbrain.modeling.dto.exportClues.ExportCluesDto;
import cn.szhg.smartbrain.modeling.entity.ModelInfo;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface ModelInfoService extends IService<ModelInfo> {

    /**
     * 获取所有模型信息
     */
    List<ModelInfo> queryModelInfo();

    /**
     * 获取指定模型信息
     */
    List<ModelInfo> queryAppointModelInfo(ExportCluesDto exportCluesDto);
} 