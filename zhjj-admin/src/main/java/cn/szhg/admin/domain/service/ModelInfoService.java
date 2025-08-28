package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.ModelInfo;
import cn.szhg.api.admin.response.data.ModelInfoWithMenuId;
import cn.szhg.base.response.MultiResponse;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface ModelInfoService extends IService<ModelInfo> {
    /**
     * 查询所有模型信息
     * @return List<ModelInfoWithMenuId> 模型信息和菜单id
     */
    List<ModelInfoWithMenuId> selectModelInfoWithMenuId();
}
