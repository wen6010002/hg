package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.smartbrain.vo.executiveTrace.ImageDataVO;
import cn.szhg.api.smartbrain.vo.overview.CheckSplashedVo;
import cn.szhg.api.smartbrain.vo.overview.CheckStatisticsVo;
import cn.szhg.smartbrain.modeling.dto.image.ImageFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.image.ImageFocusEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.entity.utils.AssignValuesBasedOnTimeUtils;
import cn.szhg.smartbrain.modeling.entity.utils.EntityTypeMapperUtils;
import cn.szhg.smartbrain.modeling.entity.utils.UserMapUtil;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ImageFocusMapper;
import cn.szhg.smartbrain.modeling.service.ImageFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.ImageFocusVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.groupAndCountImage;
import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.splitAndAddOnlyNameImage;
import static cn.szhg.smartbrain.modeling.entity.utils.DropDuplicatesUtils.*;


@Service
@Slf4j
@RequiredArgsConstructor
public class ImageFocusServiceImpl implements ImageFocusService {

    private final ImageFocusMapper imageFocusMapper;
    private final CheckFacadeService checkFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;
    private final SysUserFacadeService sysUserFacadeService;




    @Override
    public Page<ImageFocusVo> queryImageFocus(Page<ImageFocusRequestDto> page, ImageFocusRequestDto imageFocusRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(imageFocusRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return imageFocusMapper.selectImageFocusOther(page,imageFocusRequestDto,activeList,customsCodeList );
        }else {
            return imageFocusMapper.selectImageFocus(page,imageFocusRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getImageFocusTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(imageFocusMapper.selectCount(
                    new LambdaQueryWrapper<ImageFocusEntity>()
                            .eq(ImageFocusEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(imageFocusMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName().getData());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createImageEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        ImageFocusEntity imageFocusEntity = imageFocusMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(imageFocusEntity.getCustomsCode(),imageFocusEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setIEFlag(imageFocusEntity.getIEFlag());
        allCluesEntityNew.setEntityName(imageFocusEntity.getRegulatoryObjectName());
        allCluesEntityNew.setEntityType(imageFocusEntity.getRegulatoryObjectType());
        allCluesEntityNew.setAscription(imageFocusEntity.getSupervisoryObjectName());
        allCluesEntityNew.setStartTime(imageFocusEntity.getStartTime());
        allCluesEntityNew.setEndTime(imageFocusEntity.getEndTime());

        return allCluesEntityNew;
    }

    @Override
    public List<CheckDetailResponseVo> queryImageFocusDetail(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> headManifestExams = checkFacadeService.selectImageCheckFocusDetail(checkDetailRequestDto).getDatas();
        return CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);
    }

    @Override
    public List<CheckStatisticsVo> queryImageFocusStatistics(CheckDetailRequestDto checkDetailRequestDto) {

        // 1. 参数预处理
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));

        // 2. 查询当前企业数据
        List<HeadManifestExam> headManifestExams = checkFacadeService.selectImageCheckFocusDetail(checkDetailRequestDto).getDatas();
        if (CollUtil.isEmpty(headManifestExams)) {
            log.info("查询数据为空！");
            return new ArrayList<>();
        }

        List<CheckDetailResponseVo> currentList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);

        // 3. 查询全部企业数据（复用请求参数，清空企业名）
        checkDetailRequestDto.setEntityName("");
        List<HeadManifestExam> headManifestExamAll = checkFacadeService.selectImageCheckFocusDetail(checkDetailRequestDto).getDatas();
        List<CheckDetailResponseVo> allList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExamAll);

        // 4. 根据人员类型处理数据并设置分组键
        List<CheckDetailResponseVo> processedCurrent = processByPersonType(checkDetailRequestDto, currentList);
        List<CheckDetailResponseVo> processedAll = processByPersonType(checkDetailRequestDto, allList);

        // 5. 去重并设置唯一键（如时间范围等）
        processDuplicatesAndSetOnlyKey(checkDetailRequestDto, processedCurrent, processedAll);

        // 6. 统计分组
        Map<String, CheckStatisticsVo> currentStats = groupAndCountImage(processedCurrent);
        Map<String, CheckStatisticsVo> allStats = groupAndCountImage(processedAll);

        // 7. 合并结果
        return mergeStatisticsResults(currentStats, allStats);
    }

    @Override
    public CheckSplashedVo queryImageFocusSplashed(CheckDetailRequestDto checkDetailRequestDto) {
        // 1. 参数预处理
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));

        // 2. 查询数据
        List<HeadManifestExam> examList = checkFacadeService.selectFreightImage(checkDetailRequestDto).getDatas();
        if (CollUtil.isEmpty(examList)) {
            log.info("查询数据为空！");
            return new CheckSplashedVo();
        }

        List<CheckDetailResponseVo> voList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(examList);

        // 3. 根据人员类型处理数据（核心差异点）
        processByPersonTypeForScatter(checkDetailRequestDto, voList);

        // 4. 统一分配时间与 Y 轴（共用逻辑）
        for (CheckDetailResponseVo vo : voList) {
            vo.setScatterTime(vo.getMacCheckDate());
            // 注意：onlyPerson 已在 processByPersonTypeForScatter 中设置
            vo.setScatterYaxis(vo.getOnlyPerson());
        }

        // 5. 构造返回结果
        CheckSplashedVo result = new CheckSplashedVo();
        result.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(voList));
        result.setStartTime(checkDetailRequestDto.getStartTime());
        result.setEndTime(checkDetailRequestDto.getEndTime());

        return result;
    }
    /**
     * 补全机检人员关号+姓名
     * */
    @Override
    public List<UserInfo> selectUserInfo() {
        return sysUserFacadeService.selectUserInfo().getDatas();
    }

    @Override
    public ImageDataVO getImageOverview(String id, String modelCode) {
        ImageFocusEntity imageFocusEntity = imageFocusMapper.selectById(id);
        if (ObjectUtil.isNull(imageFocusEntity)) {
            log.info("获取审像集中度总览数据为空！");
            return new ImageDataVO();
        }
        CheckDetailRequestDto checkDetailRequestDto =new CheckDetailRequestDto(imageFocusEntity.getRegulatoryObjectName(),imageFocusEntity.getRegulatoryObjectType(),
                imageFocusEntity.getSupervisoryObjectName(),imageFocusEntity.getSupervisoryObjectType(),imageFocusEntity.getIEFlag(),
                null,imageFocusEntity.getTrafModeCn(),imageFocusEntity.getCustomsCode(),
                imageFocusEntity.getStartTime(),imageFocusEntity.getEndTime(),modelCode);

        ImageDataVO imageDataVO = new ImageDataVO();
        imageDataVO.setCheckStatisticsVos(queryImageFocusStatistics(checkDetailRequestDto));
        imageDataVO.setCheckSplashedVo(queryImageFocusSplashed(checkDetailRequestDto));
        return imageDataVO;
    }


    private List<CheckDetailResponseVo> processByPersonType(CheckDetailRequestDto dto, List<CheckDetailResponseVo> list) {
        if (ParamsType.CHIEF.getCode().equals(dto.getPersonType())) {
            // 审批科长：使用 macChief 作为人员标识
            return list.stream().peek(vo ->
                    vo.setOnlyPerson(UserMapUtil.getMappingValue(vo.getMacChief()))
            ).collect(Collectors.toList());
        } else {
            // 查验人员：拆分并设置 onlyPerson
            return splitAndAddOnlyNameImage(list);
        }
    }


    private List<CheckStatisticsVo> mergeStatisticsResults(
            Map<String, CheckStatisticsVo> currentStats,
            Map<String, CheckStatisticsVo> allStats) {

        List<CheckStatisticsVo> result = new ArrayList<>();

        for (Map.Entry<String, CheckStatisticsVo> entry : currentStats.entrySet()) {
            String key = entry.getKey();
            CheckStatisticsVo currentVo = entry.getValue();
            CheckStatisticsVo allVo = allStats.getOrDefault(key, new CheckStatisticsVo());

            // 设置“全部企业”统计数据，避免 null
            currentVo.setCheckAllCount(allVo.getCheckCount());
            currentVo.setCaughtAllCount(allVo.getCaughtCount());
            currentVo.setCaughtAllRate(allVo.getCaughtRate());

            result.add(currentVo);
        }

        return result;
    }

    private void processByPersonTypeForScatter(CheckDetailRequestDto dto, List<CheckDetailResponseVo> voList) {
        if (ParamsType.CHIEF.getCode().equals(dto.getPersonType())) {
            // 审批科长：使用 macChief
            processDuplicatesAndSetChief(dto, voList);
            voList.forEach(vo ->
                    vo.setOnlyPerson(UserMapUtil.getMappingValue(vo.getMacChief()))
            );
        } else {
            // 查验人员：拆分 + 设置 onlyPerson
            List<CheckDetailResponseVo> splitList = splitAndAddOnlyNameImage(voList);
            // 替换原列表内容（保持引用）
            voList.clear();
            voList.addAll(splitList);
            processDuplicatesAndSetCheckPerson(dto, voList);
        }
    }

}
