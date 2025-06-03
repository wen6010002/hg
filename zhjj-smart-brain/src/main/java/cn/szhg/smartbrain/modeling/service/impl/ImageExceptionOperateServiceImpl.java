package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.smartbrain.modeling.dto.integrated.ImageExceptionOperateRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.integrated.ImageExceptionOperateEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ImageExceptionOperateMapper;
import cn.szhg.smartbrain.modeling.service.ImageExceptionOperateService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.integrated.ImageExceptionOperateVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Service
@Slf4j
public class ImageExceptionOperateServiceImpl implements ImageExceptionOperateService {

    @Autowired
    private ImageExceptionOperateMapper imageExceptionOperateMapper;

    @Autowired
    private CheckFacadeService checkFacadeService;

    @Override
    public Page<ImageExceptionOperateVo> queryImageExceptionOperate(Page<ImageExceptionOperateRequestDto> page, ImageExceptionOperateRequestDto ImageExceptionOperateRequestDto) {
        if (ImageExceptionOperateRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return imageExceptionOperateMapper.selectImageExceptionOperateOther(page,ImageExceptionOperateRequestDto,activeList);
        } else if (ImageExceptionOperateRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return imageExceptionOperateMapper.selectImageExceptionOperateOther(page,ImageExceptionOperateRequestDto,activeList);
        }else {
            return imageExceptionOperateMapper.selectImageExceptionOperate(page,ImageExceptionOperateRequestDto);
        }
    }

    @Override
    public DataTopVo getImageExceptionOperateTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(imageExceptionOperateMapper.selectHandleNum());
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
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        QueryWrapper<ImageExceptionOperateEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", problemId);
        ImageExceptionOperateEntity imageExceptionOperateEntity = imageExceptionOperateMapper.selectOne(queryWrapper);
        allCluesEntityNew.setClueId(imageExceptionOperateEntity.getId());
        allCluesEntityNew.setIEFlag(imageExceptionOperateEntity.getIEFlag());
        allCluesEntityNew.setStatus(imageExceptionOperateEntity.getActive());
        allCluesEntityNew.setEntityName(imageExceptionOperateEntity.getEntityName());
        allCluesEntityNew.setEntityType(imageExceptionOperateEntity.getEntityType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(imageExceptionOperateEntity.getCustomsCode());
        allCluesEntityNew.setAscription(imageExceptionOperateEntity.getProblemEntity());
        allCluesEntityNew.setStartTime(imageExceptionOperateEntity.getStartTime());
        allCluesEntityNew.setEndTime(imageExceptionOperateEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);
        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

}
