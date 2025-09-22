package cn.szhg.smartbrain.performance.service;

import cn.szhg.smartbrain.performance.dto.ModelCluesDto;
import cn.szhg.smartbrain.performance.vo.ModelCluesVO;
import cn.szhg.smartbrain.performance.vo.ModelWorkVO;
import cn.szhg.smartbrain.performance.vo.OperateRecordVo;

import java.util.List;

public interface ModelCluesService {

    /**
     * 获取模型运行数据
     * @return 运行数据
     */
    List<ModelWorkVO> getWorkingData(ModelCluesDto modelCluesDto);


    /**
     * 获取模型线索数据
     * @return 线索数据
     */
    List<ModelCluesVO> getModelCluesData(ModelCluesDto modelCluesDto);

    /**
     * 获取个人办结情况
     * @return 个人办结情况
     */
    List<OperateRecordVo> getPersonalInformation();

}
