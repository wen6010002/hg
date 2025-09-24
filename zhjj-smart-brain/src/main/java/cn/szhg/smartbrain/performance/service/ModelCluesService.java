package cn.szhg.smartbrain.performance.service;

import cn.szhg.smartbrain.performance.dto.ModelCluesDto;
import cn.szhg.smartbrain.performance.dto.NotificationDto;
import cn.szhg.smartbrain.performance.vo.ModelCluesVO;
import cn.szhg.smartbrain.performance.vo.ModelWorkVO;
import cn.szhg.smartbrain.performance.vo.OperateRecordVo;
import cn.szhg.smartbrain.performance.vo.PersonalCluesVo;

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
    List<OperateRecordVo> getPersonalCompleteInfo();

    /**
     * 获取个人涉及线索情况
     * @return 个人线索情况
     */
    List<PersonalCluesVo> getPersonalCluesInfo(ModelCluesDto modelCluesDto);


    /**
     * 线索异常未处理(超过5天没有了结)
     */
    List<PersonalCluesVo> getAbnormalClues(ModelCluesDto modelCluesDto);

    /**
     * 配置提醒
     */
    Boolean AbnormalClues(NotificationDto notificationDto);
}
