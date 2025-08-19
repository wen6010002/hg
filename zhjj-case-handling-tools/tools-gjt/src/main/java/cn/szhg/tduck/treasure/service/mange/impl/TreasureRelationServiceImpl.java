package cn.szhg.tduck.treasure.service.mange.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.generator.SnowflakeGenerator;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.personnel.constant.PersonnelInformationConstants;
import cn.szhg.tduck.personnel.entity.Accommodation;
import cn.szhg.tduck.personnel.entity.PersonnelInformation;
import cn.szhg.tduck.personnel.entity.PersonnelRuleEntity;
import cn.szhg.tduck.personnel.service.Impl.AccomdationServiceImpl;
import cn.szhg.tduck.personnel.service.Impl.PersonnelInformationServiceImpl;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRelationEntity;
import cn.szhg.tduck.treasure.mapper.TreasureRelationMapper;
import cn.szhg.tduck.treasure.service.impl.TreasureFileServiceImpl;
import cn.szhg.tduck.treasure.service.mange.TreasureRelationService;
import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 人员关系Service业务层处理
 *
 * @author tduck
 * @date 2024-02-05 14:18:58
 */
@Service
@RequiredArgsConstructor
public class TreasureRelationServiceImpl extends ServiceImpl<TreasureRelationMapper, TreasureRelationEntity> implements TreasureRelationService {

    @Autowired
    @Lazy
    public TreasureFileServiceImpl treasureFileService;

    private final PersonnelInformationServiceImpl personnelInformationService;

    private final AccomdationServiceImpl accomdationService;


    private final SnowflakeGenerator snowflakeGenerator;


    @Override
    public Boolean saveTreasureRelationEntity(TreasureRelationEntity treasureRelation) {
        treasureRelation.buildGroupName();
        return save(treasureRelation);
    }


    @Override
    public List<TreasureRelationEntity> readRelationByExcel(List<TreasureFileEntity> fileList) {
        String caseId=fileList.getFirst().getCaseId();
        List<TreasureRelationEntity> infoList=new ArrayList<>();
        List<Accommodation> accommodationList=new ArrayList<>();
        List<PersonnelInformation> personnelInformationList=new ArrayList<>();

        for(TreasureFileEntity treasureFile:fileList){
            if(treasureFile==null||!TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode().equals(treasureFile.getStatus())){
                continue;
            }


            String fileId = treasureFile.getId();
            String filePath = treasureFile.getFilePath();
            if (StrUtil.isBlank(filePath)) {
                treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_CONTENT_EMPTY, "未获取到表头，请检查该文件是否正确！");
                continue;
            }
            Map<String,Integer> headMap=null;
            try(InputStream inputStream= OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath())){
                headMap = TransactionExcelUtils.getExcelHeadMap(inputStream, treasureFile);
            }catch (Exception  e){
                treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
                treasureFile.setRemarks("提取失败1");
                treasureFileService.updateById(treasureFile);
                continue;
            }
            int index=matchRule(headMap);
            if(index==-1){
                continue;
            }
            Map<String,String> ruleDict= PersonnelInformationConstants.RULE_LIST.get(index-1).getRuleMap();
            treasureFileService.updateTreasureFileStatus(treasureFile,TreasureFileStatusEnum.FILE_EXTRACTION_ING,"提取中");
            treasureFileService.updateById(treasureFile);

            Map<String,List<Integer>> reflectMap=null;
            if (CollUtil.isNotEmpty(ruleDict)) {
                reflectMap =TransactionExcelUtils.getDictReflectMap(ruleDict, headMap);
            }


            InputStream inputStream=OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());

            try{
                if(index==1){
                    List<TreasureRelationEntity> temp=TransactionExcelUtils.getTreasureRelationListByReadExcel(inputStream,treasureFile,reflectMap,headMap,TreasureRelationEntity.class);
                    temp.forEach(item->{
                        item.setCaseId(caseId);
                        item.buildGroupName();
                    });
                    infoList.addAll(temp);
                }
                else if(index==2){
                    List<PersonnelInformation> temp=TransactionExcelUtils.getTreasureRelationListByReadExcel(inputStream,treasureFile,reflectMap,headMap,PersonnelInformation.class);
                    temp.forEach(item->{
                        item.setId(snowflakeGenerator.next().toString());
                    });
                    personnelInformationService.saveBatch(temp);
                    personnelInformationList.addAll(temp);

                }
                else if(index==3){
                    List<Accommodation> temp=TransactionExcelUtils.getTreasureRelationListByReadExcel(inputStream,treasureFile,reflectMap,headMap,Accommodation.class);
                    temp.forEach(item->{
                        item.setId(snowflakeGenerator.next().toString());
                    });
                    accomdationService.saveBatch(temp);
                    accommodationList.addAll(temp);
                }


            }catch (Exception e){
                treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
                treasureFile.setRemarks("数据格式出现异常，请检查该文件是否正确！");
                System.out.printf("文件%s，数据提取失败，异常信息%s%n", treasureFile, e.getMessage());
                treasureFileService.updateById(treasureFile);
            }
        }
        List<String> fileIds=fileList.stream().map(TreasureFileEntity::getId).collect(Collectors.toList());
        treasureFileService.deleteFileByFileIds(fileIds,fileList.getFirst().getCaseId());


        int size = personnelInformationList.size();
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) { // j从i+1开始，避免重复比较
                if (personnelInformationList.get(i).getIdCard().equals(personnelInformationList.get(j).getIdCard())) {
                    continue;
                }
                if (personnelInformationList.get(i).getHashMix().equals(personnelInformationList.get(j).getHashMix())) {
                    // 获取两个姓名
                    String name1 = personnelInformationList.get(i).getName();
                    String name2 = personnelInformationList.get(j).getName();

                    TreasureRelationEntity treasureRelation = new TreasureRelationEntity();
                    treasureRelation.setName(name1);
                    treasureRelation.setTradingCounterpartyName(name2);

                    treasureRelation.setRelation("同户籍");
                    treasureRelation.setRemarks("同住址关系");
                    treasureRelation.setCaseId(caseId);
                    treasureRelation.buildGroupName();
                    infoList.add(treasureRelation);
                }
            }
        }


        int len = accommodationList.size();
        for (int i = 0; i < len; i++) {
            for (int j = i + 1; j < len; j++) { // j从i+1开始，避免重复比较
                if (accommodationList.get(i).getIdCard().equals(accommodationList.get(j).getIdCard())) {
                    continue;
                }
                if (accommodationList.get(i).getHashMix().equals(accommodationList.get(j).getHashMix())
                        && accommodationList.get(i).hasTimeIntersection(accommodationList.get(j))) {

                    // 获取两个姓名
                    String name1 = accommodationList.get(i).getName();
                    String name2 = accommodationList.get(j).getName();

                    TreasureRelationEntity treasureRelationEntity = new TreasureRelationEntity();
                    treasureRelationEntity.setName(name1);
                    treasureRelationEntity.setTradingCounterpartyName(name2);

                    treasureRelationEntity.setRelation("同住宿关系");
                    treasureRelationEntity.setCaseId(caseId);
                    treasureRelationEntity.buildGroupName();
                    infoList.add(treasureRelationEntity);
                }
            }
        }

        saveBatch(infoList);
        return infoList;
    }


    /*@Override
    public List<TreasureRelationEntity> readCenusByExcel(List<TreasureFileEntity> fileList) {
        String caseId=fileList.getFirst().getCaseId();
        List<TreasureRelationEntity> infoList=new ArrayList<>();
        List<PersonnelInformation> personnelInformationList=new ArrayList<>();
        for(TreasureFileEntity treasureFile:fileList){
            if(treasureFile==null||!TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode().equals(treasureFile.getStatus())){
                continue;
            }


            String fileId = treasureFile.getId();
            String filePath = treasureFile.getFilePath();
            if (StrUtil.isBlank(filePath)) {
                treasureFileService.updateTreasureFileStatus(treasureFile, TreasureFileStatusEnum.FILE_CONTENT_EMPTY, "未获取到表头，请检查该文件是否正确！");
                continue;
            }
            Map<String,Integer> headMap=null;
            try(InputStream inputStream= OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath())){
                headMap = TransactionExcelUtils.getExcelHeadMap(inputStream, treasureFile);
            }catch (Exception  e){
                treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
                treasureFile.setRemarks("提取失败1");
                treasureFileService.updateById(treasureFile);
                continue;
            }
            int index=matchRule(headMap);
            Map<String,String> ruleDict= PersonnelInformationConstants.RULE_LIST.get(index-1).getRuleMap();


            Map<String,List<Integer>> reflectMap=null;
            if (CollUtil.isNotEmpty(ruleDict)) {
                reflectMap =TransactionExcelUtils.getDictReflectMap(ruleDict, headMap);
            }


            InputStream inputStream=OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());

            try{
                    List<PersonnelInformation> temp=TransactionExcelUtils.getTreasureRelationListByReadExcel(inputStream,treasureFile,reflectMap,headMap,PersonnelInformation.class);
                    temp.forEach(item->{
                        item.setId(snowflakeGenerator.next().toString());
                    });
                    personnelInformationService.saveBatch(temp);
                    personnelInformationList.addAll(temp);
            }catch (Exception e){
                treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
                treasureFile.setRemarks("数据格式出现异常，请检查该文件是否正确！");
                System.out.printf("文件%s，数据提取失败，异常信息%s%n", treasureFile, e.getMessage());
                treasureFileService.updateById(treasureFile);
            }
        }


        int size=personnelInformationList.size();
        for(int i=0;i<size;i++){
            for(int j=0;j<size&&j!=i&&!personnelInformationList.get(i).getIdCard().equals(personnelInformationList.get(j).getIdCard());j++){
                if(personnelInformationList.get(i).getHashMix().equals(personnelInformationList.get(j).getHashMix())){
                    TreasureRelationEntity treasureRelation=new TreasureRelationEntity();
                    treasureRelation.setName(personnelInformationList.get(i).getName());
                    treasureRelation.setTradingCounterpartyName(personnelInformationList.get(j).getName());
                    treasureRelation.setRelation("同户籍关系");
                    treasureRelation.setCaseId(caseId);
                    infoList.add(treasureRelation);
                }
            }
        }


        saveBatch(infoList);
        return infoList;
    }*/

    private int matchRule(Map<String,Integer> headMap){
        List<PersonnelRuleEntity> ruleList = PersonnelInformationConstants.RULE_LIST;
        for (PersonnelRuleEntity rule : ruleList) {
            Map<String,String> ruleDict=rule.getRuleMap();
            boolean isMatch = ruleDict.values().stream().allMatch(value -> {
                boolean contains = headMap.containsKey(value);
                return contains;
            });
            if(isMatch){
                return rule.getSort();
            }
        }
        return -1;
    }
}
