package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.HandlingCluesRequestDto;
import cn.szhg.smartbrain.modeling.dto.OperateRecordRequestDto;
import cn.szhg.smartbrain.modeling.entity.ModelVersionEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ModelPublicMapper;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.vo.ModelProcessVo;
import cn.szhg.smartbrain.modeling.vo.ModelReferenceVo;
import cn.szhg.smartbrain.modeling.vo.OperateRecordVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import static cn.szhg.smartbrain.home.untils.UUIDUtils.getUUIDWithoutDashes;

@Service
@Slf4j
public class ModelPublicServiceImpl implements ModelPublicService {

    @Autowired
    private ModelPublicMapper modelPublicMapper;
    @Override
    public List<OperateRecordVo> getHistoryResult(OperateRecordRequestDto operateRecordRequestDto) {
        return modelPublicMapper.getHistoryResult(operateRecordRequestDto);
    }

    @Override
    public Boolean HandlingClues(HandlingCluesRequestDto handlingCluesRequestDto) {
        String modelCode = modelPublicMapper.selectModelCode(handlingCluesRequestDto.getModelCode());
        HandlingCluesRequestDto handlingCluesRequestNew = new HandlingCluesRequestDto();
        // TODO: 2025/4/17  操作人

        handlingCluesRequestNew.setModelCode(modelCode);
        handlingCluesRequestNew.setStatus(handlingCluesRequestDto.getStatus());
        handlingCluesRequestNew.setOperateReason(handlingCluesRequestDto.getOperateReason());
        handlingCluesRequestNew.setProblemId(handlingCluesRequestDto.getProblemId());
        handlingCluesRequestNew.setHandleTime(handlingCluesRequestDto.getHandleTime());
        handlingCluesRequestNew.setUuid(getUUIDWithoutDashes());

        /**
         * 更新线索状态
         */
        try{
             modelPublicMapper.updateClue(handlingCluesRequestNew);
        }catch (Exception e){
            log.error("线索更新失败：{}", e.getMessage());
            throw new RuntimeException("线索更新失败:"+e.getMessage());
        }

        /**
         * 添加处理记录
         */
        try{
            modelPublicMapper.addClue(handlingCluesRequestNew);
        }catch (Exception e){
            log.error("添加处理记录失败：{}", e.getMessage());
            throw new RuntimeException("添加处理记录失败："+e.getMessage());
        }

        /**
         * 添加到总处理记录
         */
        // TODO: 2025/4/18 需要完成所有模型表的实体类
//        try{
//            List<AllCluesEntity> allCluesEntityNew =  modelPublicMapper.selectHandleClue(handlingCluesRequestNew.getModelCode(),handlingCluesRequestNew.getProblemId());
//
//            modelPublicMapper.addClue(handlingCluesRequestNew);
//        }catch (Exception e){
//            log.error("添加处理记录到总表失败：{}", e.getMessage());
//            throw new RuntimeException("添加处理记录到总表失败:"+e.getMessage());
//        }
        return Boolean.TRUE;
    }

    @Override
    public String test(String num) {
        try{
            int result = Integer.parseInt(num);
            return "测试完成，结果为：" + result;
        }catch (Exception e){
            log.error("添加处理记录失败：{}", e.getMessage());
            throw new IllegalArgumentException("添加处理记录失败!");
        }
    }


    /**
     * 获取模型版本更新信息
     */
    @Override
    public List<ModelVersionEntity> getModelVersion(String modelCode) {
        return modelPublicMapper.getModelVersion(modelCode);
    }

    @Override
    public List<ModelProcessVo> getModelProcess(String modelCode) {
        return modelPublicMapper.getModelProcess(modelCode);
    }

    @Override
    public List<ModelReferenceVo> getModelReference(String modelCode) {
        return modelPublicMapper.getModelReference(modelCode);
    }
}
