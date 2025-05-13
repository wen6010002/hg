package cn.szhg.tduck.police.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.generator.SnowflakeGenerator;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.common.util.JsonUtils;
import cn.szhg.tduck.police.dto.PoliceRepeatDto;
import cn.szhg.tduck.police.dto.PoliceTransactionDto;
import cn.szhg.tduck.police.entity.PeopleCensusEntity;
import cn.szhg.tduck.police.service.PoliceFileService;
import cn.szhg.tduck.police.utils.CenusExcelUtils;
import cn.szhg.tduck.police.utils.TransExcelUtils;
import cn.szhg.tduck.police.vo.PeopleRepeatVo;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.constants.TreasureTransformRuleConstants;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatus1Enum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileTransformStatusEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFilterTypeEnum;
import cn.szhg.tduck.treasure.dto.TimeDto;
import cn.szhg.tduck.treasure.entity.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.TreasureRuleFilterEntity;
import cn.szhg.tduck.treasure.entity.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.manage.FilterManager;
import cn.szhg.tduck.treasure.mapper.TreasureFileMapper;
import cn.szhg.tduck.treasure.mapper.TreasureRuleTransformMapper;
import cn.szhg.tduck.treasure.service.TreasureFileService;
import cn.szhg.tduck.treasure.service.TreasureRuleFilterService;
import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
import cn.szhg.tduck.treasure.util.AsyncRunProcessUtils;
import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
public class PoliceFileServiceImpl extends ServiceImpl<TreasureFileMapper,  TreasureFileEntity> implements PoliceFileService  {

    @Resource
    private TreasureRuleTransformService treasureRuleTransformService;

    @Resource
    private CaffeineUtils caffeineUtils;

    @Resource
    private FilterManager filterManager;

    @Resource
    private TreasureFileService treasureFileService;

    @Resource
    private TreasureRuleFilterService treasureRuleFilterService;

    @Resource
    private TreasureRuleTransformMapper treasureRuleTransformMapper;

    @Resource
    private SnowflakeGenerator snowflakeGenerator;






    @Override
    public PoliceRepeatDto asyncGovernData(String processKey, String fileId) {
        List<PoliceTransactionDto>  policeTransactionDtos=getDataList(processKey,fileId);
        for(PoliceTransactionDto policeTransactionDto:policeTransactionDtos){
            System.out.println(policeTransactionDto.getInfoList());
        }
        TreasureFileEntity file = getById(fileId);
        if (!StrUtil.equals(file.getStatus(), TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode())
                &&!StrUtil.equals(file.getStatus(),TreasureFileStatusEnum.FILE_CONTENT_EMPTY.getCode())){
            caffeineUtils.put(fileId+"_status", 60);
        }
        if (ObjectUtil.isNotNull(policeTransactionDtos)&& !policeTransactionDtos.isEmpty()){
           PoliceTransactionDto policeTransactionDto = policeTransactionDtos.getFirst();
           duplicate(policeTransactionDto.getFileId(), policeTransactionDto.getInfoList());
           return new PoliceRepeatDto(policeTransactionDto.getCaseId(),policeTransactionDto.getFileId(),policeTransactionDto.getInfoList());
        }
        return null;
    }

    /**
     * 源文件中判断数据是否重复
     * @param fileId
     * @param infoList
     */
    private void duplicate(String fileId, List<PeopleCensusEntity> infoList) {
        TreasureFileEntity treasureFile = baseMapper.selectById(fileId);
        if (ObjectUtil.isNull(treasureFile)) {
            // 处理文件不存在的情况
            return;
        }

        Map<String,List<PeopleCensusEntity>> hashmap=new HashMap<>();
        for (PeopleCensusEntity entity : infoList) {
            String key = entity.getIdentityCard();
            hashmap.computeIfAbsent(key, k -> new ArrayList<>()).add(entity);
        }

        List<PeopleRepeatVo> repeatInfoList = new ArrayList<>();
        for (List<PeopleCensusEntity> entities : hashmap.values()) {
            if (entities.size() > 1) {
                PeopleRepeatVo repeatVo = new PeopleRepeatVo();
                repeatVo.setChildren(entities.subList(1, entities.size()));
                BeanUtil.copyProperties(entities.get(0), repeatVo);
                repeatInfoList.add(repeatVo);
            }
        }

        if (!repeatInfoList.isEmpty()) {
            caffeineUtils.put("file" + fileId, repeatInfoList);
            treasureFile.setFileStatus(TreasureFileStatus1Enum.FILE_DUPLICATE.getCode());
            treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
            treasureFile.setRemarks("数据重复,请确定数据是否替换或保留原数据");
            updateById(treasureFile);
        }

    }


    private List<PoliceTransactionDto> getDataList(String processKey, String fileId) {
        Map<String, String> ruleDict = new HashMap<>();
        // 添加字段映射规则（注意字段名要和实体类完全一致）
        ruleDict.put("name", "姓名");
        ruleDict.put("sex", "性别");
        ruleDict.put("identityCard", "身份证号");
        ruleDict.put("birthday", "出生日期");
        ruleDict.put("userdName", "曾用名");  // 注意实体类字段是 userdName（疑似拼写错误？）
        ruleDict.put("nativePlace", "籍贯");  // 实体类中的籍贯字段是 nativePlace
        ruleDict.put("height", "身高");
        ruleDict.put("workjob", "职业");
        ruleDict.put("householdPlace", "户籍地划分");
        ruleDict.put("nativeCountry", "籍贯国家");
        ruleDict.put("birthPlace", "出生地区划");
        ruleDict.put("militaryService", "兵役情况");
        ruleDict.put("deadDate", "死亡日期");
        ruleDict.put("culture", "文化程度");
        ruleDict.put("maritalStatus", "婚姻状况");
        ruleDict.put("household", "户籍地");
        ruleDict.put("status", "人员状态");
        ruleDict.put("workUnit", "从业单位");
        ruleDict.put("image", "照片");
        TreasureRuleTransformEntity treasureRuleTransformEntity=new TreasureRuleTransformEntity();
        treasureRuleTransformEntity.setRule(ruleDict.toString());
        treasureRuleTransformEntity.setName("户籍转换规则");
        treasureRuleTransformEntity.setId(fileId);
        treasureRuleTransformEntity.setVersion(1);
        treasureRuleTransformMapper.insert(treasureRuleTransformEntity);


        LocalDateTime localDateTime=LocalDateTime.now();
        System.out.println("开始时间:"+localDateTime);

        TimeInterval timer= DateUtil.timer();
        List<PoliceTransactionDto> policeTransactionDtos = new ArrayList<>();
        // 表头
        Map<String, Integer> excelHeadMap;
        // 映射
        Map<String, List<Integer>> reflectMap;

        try{
            TreasureFileEntity treasureFile = baseMapper.selectById(fileId);
            if(ObjectUtil.isNotNull(treasureFile)&&ObjectUtil.equals(treasureFile.getStatus(), TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())){
                InputStream inputStream=OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
                excelHeadMap=TransactionExcelUtils.getExcelHeadMap(inputStream,treasureFile);
                if(CollUtil.isNotEmpty(excelHeadMap)){
                    reflectMap=TransactionExcelUtils.getDictReflectMap(ruleDict,excelHeadMap);
                    inputStream=OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
                    try{
                        String caseId=treasureFile.getCaseId();
                        PoliceTransactionDto policeTransactionDto=new PoliceTransactionDto();
                        policeTransactionDto.setCaseId(caseId);
                        policeTransactionDto.setFileId(treasureFile.getId());

                    }
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return policeTransactionDtos;
    }




    @Override
    public CompletableFuture<Void> extractData(String fileId, Map<String, Object> resultMap) {
        System.out.println("数据提取开始");
        // 1. 构建自定义规则
        Map<String,Integer> excelHeadMap=new HashMap<>(20);
        List<TreasureRuleTransformEntity> transformList = new ArrayList<>(1);
        TreasureRuleTransformEntity rule = new TreasureRuleTransformEntity();
        rule.setId(fileId);


        Map<String, String> ruleDict = new HashMap<>();
        // 添加字段映射规则（注意字段名要和实体类完全一致）
        ruleDict.put("name", "姓名");
        ruleDict.put("sex", "性别");
        ruleDict.put("identityCard", "身份证号");
        ruleDict.put("birthday", "出生日期");
        ruleDict.put("userdName", "曾用名");  // 注意实体类字段是 userdName（疑似拼写错误？）
        ruleDict.put("nativePlace", "籍贯");  // 实体类中的籍贯字段是 nativePlace
        ruleDict.put("height", "身高");
        ruleDict.put("workjob", "职业");
        ruleDict.put("householdPlace", "户籍地划分");
        ruleDict.put("nativeCountry", "籍贯国家");
        ruleDict.put("birthPlace", "出生地区划");
        ruleDict.put("militaryService", "兵役情况");
        ruleDict.put("deadDate", "死亡日期");
        ruleDict.put("culture", "文化程度");
        ruleDict.put("maritalStatus", "婚姻状况");
        ruleDict.put("household", "户籍地");
        ruleDict.put("status", "人员状态");
        ruleDict.put("workUnit", "从业单位");
        ruleDict.put("image", "照片");


        TreasureFileEntity treasureFile=getById(fileId);
        if(ObjectUtil.isNotNull(treasureFile)&&ObjectUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())&&StrUtil.isNotBlank(treasureFile.getFilePath())){
            InputStream inputStream=OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
            try{
                excelHeadMap = TransactionExcelUtils.getExcelHeadMap(inputStream, treasureFile);
                if(ObjectUtil.isNotNull(excelHeadMap)){
                    caffeineUtils.put("head"+fileId,excelHeadMap.keySet());
                    caffeineUtils.put(fileId+"_status",15);
                }
            }catch (Exception e){
                caffeineUtils.put(fileId+"_status",100);
                treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
                treasureFile.setRemarks("数据格式出现异常，请检查该文件是否正确！");
                log.warn("文件{}，数据提取失败，异常信息{}", treasureFile, e.getMessage());
                updateById(treasureFile);
                e.printStackTrace();
            }
        }
        if(CollUtil.isNotEmpty(excelHeadMap)){
            boolean isMate=true;
            for(String dictKey:ruleDict.keySet()){
                String dictValue=ruleDict.get(dictKey);
                String []dictList=dictValue.split(TreasureTransformRuleConstants.REMARK_SEPARATOR_RE_STR);
                for(String dictTmp:dictList){
                    if(StrUtil.isNotBlank(dictTmp)&&!excelHeadMap.containsKey(dictTmp)){
                        isMate=false;
                        break;
                    }
                }
                if(!isMate){
                    break;
                }
            }
            if(isMate){
                treasureFile.setTransformId(fileId);
                treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_SUCCESS.getCode());
                treasureFile.setRemarks("提取中");
                updateById(treasureFile);
                caffeineUtils.put(fileId+"_status",30);
            }
            else{
                treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
                treasureFile.setRemarks("表头匹配失败，请检查该文件是否正确！");
                caffeineUtils.put(fileId + "_status", 100);
                updateById(treasureFile);
            }
        }
        else{
            treasureFile.setStatus(TreasureFileStatusEnum.FILE_CONTENT_EMPTY.getCode());
            treasureFile.setRemarks("未获取到表头,请检查该文件是否正确！");
            caffeineUtils.put(fileId + "_status", 100);
            updateById(treasureFile);
        }
        return null;
    }


}
