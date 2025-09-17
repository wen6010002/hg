package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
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
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckStatisticsVo;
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

import static cn.szhg.smartbrain.modeling.entity.utils.CheckStatisticsUtils.*;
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
            dataTopVoNew.setPersonNum( checkFacadeService.selectPersonName());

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
        List<HeadManifestExam> headManifestExams = checkFacadeService.selectImageCheckFocusDetail(checkDetailRequestDto);
        return CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);
    }

    @Override
    public List<CheckStatisticsVo> queryImageFocusStatistics(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        /* 筛选当前企业*/
        List<HeadManifestExam> headManifestExams = checkFacadeService.selectImageCheckFocusDetail(checkDetailRequestDto);
        List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExams);
        if (CollUtil.isNotEmpty(checkDetailResponseVoList)){
            /* 筛选全部企业*/
            checkDetailRequestDto.setEntityName("");
            List<HeadManifestExam> headManifestExamAll = checkFacadeService.selectImageCheckFocusDetail(checkDetailRequestDto);

            List<CheckDetailResponseVo> checkDetailAllResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(headManifestExamAll);

            /* 当人员类型是审批科长*/
            if (checkDetailRequestDto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
                List<CheckDetailResponseVo> checkDetailResponseDuplicates = new ArrayList<>(checkDetailResponseVoList);
                List<CheckDetailResponseVo> checkDetailAllResponseDuplicates = new ArrayList<>(checkDetailAllResponseVoList);
                processDuplicatesAndSetOnlyKey(checkDetailRequestDto, checkDetailResponseDuplicates, checkDetailAllResponseDuplicates);
                /* 统一分组单位*/
                for (CheckDetailResponseVo vo : checkDetailResponseDuplicates) {
                    vo.setOnlyPerson(UserMapUtil.getMappingValue(vo.getMacChief()));
                }
                for (CheckDetailResponseVo vo : checkDetailAllResponseVoList) {
                    vo.setOnlyPerson(UserMapUtil.getMappingValue(vo.getMacChief()));
                }
                /* 统计当前企业的数据*/
                Map<String, CheckStatisticsVo> statisticsMap = groupAndCount(checkDetailResponseDuplicates);
                /* 统计全部企业的数据*/
                Map<String, CheckStatisticsVo> allStatisticsMap = groupAndCount(checkDetailAllResponseDuplicates);

                /* 将统计结果合并到一个列表中*/
                List<CheckStatisticsVo> result = new ArrayList<>();
                for (String key : statisticsMap.keySet()) {
                    CheckStatisticsVo vo = statisticsMap.get(key);
                    CheckStatisticsVo allVo = allStatisticsMap.get(key);

                    vo.setCheckAllCount(allVo.getCheckCount());
                    vo.setCaughtAllCount(allVo.getCaughtCount());
                    vo.setCaughtAllRate(allVo.getCaughtRate());

                    result.add(vo);
                }

                return result;
            }
            /* 当人员类型是查验人员*/
            else {
                List<CheckDetailResponseVo> checkDetailResponseDuplicates = splitAndAddOnlyNameImage(checkDetailResponseVoList);
                List<CheckDetailResponseVo> checkDetailAllResponseDuplicates = splitAndAddOnlyNameImage(checkDetailAllResponseVoList);
                processDuplicatesAndSetOnlyKey(checkDetailRequestDto, checkDetailResponseDuplicates, checkDetailAllResponseDuplicates);

                /* 统计当前企业的数据*/
                Map<String, CheckStatisticsVo> statisticsMap = groupAndCountImage(checkDetailResponseDuplicates);
                /* 统计全部企业的数据*/
                Map<String, CheckStatisticsVo> allStatisticsMap = groupAndCountImage(checkDetailAllResponseDuplicates);

                /* 将统计结果合并到一个列表中*/
                List<CheckStatisticsVo> result = new ArrayList<>();
                for (String key : statisticsMap.keySet()) {
                    CheckStatisticsVo vo = statisticsMap.get(key);
                    CheckStatisticsVo allVo = allStatisticsMap.get(key);

                    vo.setCheckAllCount(allVo.getCheckCount());
                    vo.setCaughtAllCount(allVo.getCaughtCount());
                    vo.setCaughtAllRate(allVo.getCaughtRate());

                    result.add(vo);
                }

                return result;
            }
        }else {
            log.info("查询数据为空！");
            return new ArrayList<>();
        }
    }

    @Override
    public CheckSplashedVo queryImageFocusSplashed(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        List<HeadManifestExam> checkDetailResponseVoLists = checkFacadeService.selectFreightImage(checkDetailRequestDto);
        if (CollUtil.isNotEmpty(checkDetailResponseVoLists)){
            List<CheckDetailResponseVo> checkDetailResponseVoList = CheckDetailConvertor.INSTANCE.mapCheckDetailToVo(checkDetailResponseVoLists);

            /* 当人员类型是审批科长*/
            if (checkDetailRequestDto.getPersonType().contains(ParamsType.CHIEF.getCode())) {
                processDuplicatesAndSetChief(checkDetailRequestDto, checkDetailResponseVoList);
                /* 按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
                    vo.setOnlyPerson(UserMapUtil.getMappingValue(vo.getMacChief()));
                    vo.setScatterTime(vo.getMacCheckDate());
                    vo.setScatterYaxis(vo.getOnlyPerson());
                }

                /* 封装返回结果*/
                CheckSplashedVo checkSplashedVo = new CheckSplashedVo();
                checkSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(checkDetailResponseVoList));
                checkSplashedVo.setStartTime(checkDetailRequestDto.getStartTime());
                checkSplashedVo.setEndTime(checkDetailRequestDto.getEndTime());

                return checkSplashedVo;

            }
            /* 当人员类型是查验人员*/
            else {
                List<CheckDetailResponseVo> checkDetailResponseDuplicates = splitAndAddOnlyNameImage(checkDetailResponseVoList);


                processDuplicatesAndSetCheckPerson(checkDetailRequestDto, checkDetailResponseDuplicates);

                /* 按照查验时间进行分配*/
                for (CheckDetailResponseVo vo : checkDetailResponseVoList) {
                    vo.setScatterTime(vo.getMacCheckDate());
                    vo.setScatterYaxis(vo.getOnlyPerson());
                }

                /* 封装返回结果*/
                CheckSplashedVo checkSplashedVo = new CheckSplashedVo();
                checkSplashedVo.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTime(checkDetailResponseVoList));
                checkSplashedVo.setStartTime(checkDetailRequestDto.getStartTime());
                checkSplashedVo.setEndTime(checkDetailRequestDto.getEndTime());

                return checkSplashedVo;
            }
        }else {
            log.info("查询数据为空！");
            return new CheckSplashedVo();
        }
    }

    /**
     * 补全机检人员关号+姓名
     * */
    @Override
    public List<UserInfo> selectUserInfo() {
        return sysUserFacadeService.selectUserInfo().getDatas();
    }

}
