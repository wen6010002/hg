package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.smartbrain.modeling.dto.integrated.ImageExceptionOperateRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.integrated.ImageExceptionOperateEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ImageExceptionOperateMapper;
import cn.szhg.smartbrain.modeling.service.ImageExceptionOperateService;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.integrated.ImageExceptionOperateVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Service
@Slf4j
@RequiredArgsConstructor
public class ImageExceptionOperateServiceImpl implements ImageExceptionOperateService {

    private final ImageExceptionOperateMapper imageExceptionOperateMapper;
    private final CheckFacadeService checkFacadeService;
    private final ModelPublicService modelPublicService;


    @Override
    public Page<ImageExceptionOperateVo> queryImageExceptionOperate(Page<ImageExceptionOperateRequestDto> page, ImageExceptionOperateRequestDto imageExceptionOperateRequestDto) {
        List<String> activeList = modelPublicService.getActiveListByCode(imageExceptionOperateRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return imageExceptionOperateMapper.selectImageExceptionOperateOther(page,imageExceptionOperateRequestDto,activeList);
        }else {
            return imageExceptionOperateMapper.selectImageExceptionOperate(page,imageExceptionOperateRequestDto);
        }
    }

    @Override
    public DataTopVo getImageExceptionOperateTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(imageExceptionOperateMapper.selectCount(
                    new LambdaQueryWrapper<ImageExceptionOperateEntity>()
                            .eq(ImageExceptionOperateEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(imageExceptionOperateMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createImageExceptionEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        ImageExceptionOperateEntity imageExceptionOperateEntity = imageExceptionOperateMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(imageExceptionOperateEntity.getCustomsCode(),imageExceptionOperateEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setIEFlag(imageExceptionOperateEntity.getIEFlag());
        allCluesEntityNew.setEntityName(imageExceptionOperateEntity.getEntityName());
        allCluesEntityNew.setEntityType(imageExceptionOperateEntity.getEntityType());
        allCluesEntityNew.setAscription(imageExceptionOperateEntity.getProblemEntity());
        allCluesEntityNew.setStartTime(imageExceptionOperateEntity.getStartTime());
        allCluesEntityNew.setEndTime(imageExceptionOperateEntity.getEndTime());

        return allCluesEntityNew;
    }

}
