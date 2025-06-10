package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.image.ImageFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.image.ImageFocusEntity;
import cn.szhg.smartbrain.modeling.entity.utils.EntityTypeMapperUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ImageFocusMapper;
import cn.szhg.smartbrain.modeling.service.ImageFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.ImageFocusVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class ImageFocusServiceImpl implements ImageFocusService {

    @Autowired
    private ImageFocusMapper imageFocusMapper;

    @Autowired
    private CheckFacadeService checkFacadeService;

    @Override
    public Page<ImageFocusVo> queryImageFocus(Page<ImageFocusRequestDto> page, ImageFocusRequestDto ImageFocusRequestDto) {
        if (ImageFocusRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return imageFocusMapper.selectImageFocusOther(page,ImageFocusRequestDto,activeList);
        } else if (ImageFocusRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return imageFocusMapper.selectImageFocusOther(page,ImageFocusRequestDto,activeList);
        }else {
            return imageFocusMapper.selectImageFocus(page,ImageFocusRequestDto);
        }
    }

    @Override
    public DataTopVo getImageFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(imageFocusMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(imageFocusMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createImageEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        ImageFocusEntity imageFocusEntity = imageFocusMapper.selectById(problemId);
        allCluesEntityNew.setClueId(imageFocusEntity.getId());
        allCluesEntityNew.setIEFlag(imageFocusEntity.getIEFlag());
        allCluesEntityNew.setStatus(imageFocusEntity.getActive());
        allCluesEntityNew.setEntityName(imageFocusEntity.getRegulatoryObjectName());
        allCluesEntityNew.setEntityType(imageFocusEntity.getRegulatoryObjectType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(imageFocusEntity.getCustomsCode());
        allCluesEntityNew.setAscription(imageFocusEntity.getSupervisoryObjectName());
        allCluesEntityNew.setStartTime(imageFocusEntity.getStartTime());
        allCluesEntityNew.setEndTime(imageFocusEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryImageFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        return checkFacadeService.selectImageCheckFocusDetail(checkDetailRequestDto);
    }

}
