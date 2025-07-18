//package cn.szhg.tduck.police.service.impl;
//
//import cn.hutool.core.bean.BeanUtil;
//import cn.hutool.core.collection.CollectionUtil;
//import cn.hutool.core.io.FileUtil;
//import cn.hutool.core.lang.generator.SnowflakeGenerator;
//import cn.hutool.core.util.CharUtil;
//import cn.hutool.core.util.IdUtil;
//import cn.hutool.core.util.ObjectUtil;
//import cn.hutool.core.util.StrUtil;
//import cn.szhg.tduck.common.util.CaffeineUtils;
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.police.listener.HeaderCheckListener;
//import cn.szhg.tduck.police.listener.PoliceCenusListener;
//import cn.szhg.tduck.police.entity.PoliceCenusEntity;
//import cn.szhg.tduck.police.mapper.PoliceCnusMapper;
//import cn.szhg.tduck.police.service.PoliceCenusService;
//import cn.szhg.tduck.storage.cloud.OssStorageFactory;
//import cn.szhg.tduck.treasure.constants.CaffeineConstants;
//import cn.szhg.tduck.treasure.constants.ProgressConstants;
//import cn.szhg.tduck.treasure.constants.enums.TreasureFileStatusEnum;
//import cn.szhg.tduck.treasure.constants.enums.TreasureFileTransformStatusEnum;
//import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
//import cn.szhg.tduck.treasure.service.TreasureFileService;
//import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
//import com.alibaba.excel.EasyExcel;
//import com.alibaba.excel.ExcelReader;
//import com.alibaba.excel.read.metadata.ReadSheet;
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//import jakarta.annotation.Resource;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.util.IOUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.IOException;
//import java.io.InputStream;
//import java.time.LocalDateTime;
//import java.util.*;
//import java.util.concurrent.CompletableFuture;
//import java.util.concurrent.Executor;
//
//
//
//@Slf4j
//@Service
//public class PoliceCenusServiceImpl extends ServiceImpl<PoliceCnusMapper, PoliceCenusEntity> implements PoliceCenusService {
//    @Resource(name="asyncExecutor")
//    private Executor executor;
//    @Autowired
//    private  CaffeineUtils caffeineUtils;
//    @Autowired
//    private TreasureFileService treasureFileService;
//
//    @Autowired
//    private SnowflakeGenerator snowflakeGenerator;
//
//    @Override
//    public synchronized Result<?> uploadFile(MultipartFile[] files,String caseId) throws IOException {
//        log.info("文件上传开始");
//        List<TreasureFileEntity> treasureFileList=new ArrayList<>();
//        if(files.length>0){
//            for(MultipartFile file:files){
//                String path= IdUtil.simpleUUID()+ CharUtil.DOT+ FileUtil.extName(file.getOriginalFilename());
//                String url=null;
//                try{
//                    url= OssStorageFactory.getStorageService().upload(file.getInputStream(),path);
//                }catch (IOException e){
//                    log.debug("上传文件异常:{}",url);
//                    throw new RuntimeException(e);
//                }
//                TreasureFileEntity treasureFile = new TreasureFileEntity();
//                treasureFile.setFileName(file.getOriginalFilename()).setFilePath(url).setUploadTime(LocalDateTime.now())
//                        .setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())
//                        .setTransformStatus(TreasureFileTransformStatusEnum.FILE_TRANSITION_NO.getCode()).setCaseId(caseId);
//                List<TreasureFileEntity> temp= getInfo(treasureFile);
//                treasureFileList.addAll(temp);
//            }
//            treasureFileService.saveBatch(treasureFileList);
//            ExtractAndSavedata(treasureFileList);
//        }
//        return Result.success(treasureFileList);
//    }
//
//    @Override
//    public Result<?> ExtractAndSavedata(List<TreasureFileEntity> fileList) {
//        String caseId=(!fileList.isEmpty()?fileList.get(0).getCaseId():null);
//        if(StrUtil.isBlank(caseId)){
//            return Result.failed("需要携带专案id");
//        }
//        List<String> ids=fileList.stream().map(TreasureFileEntity::getId).toList();
//        if(CollectionUtil.isEmpty(ids)){
//            return Result.failed("没有数据可提取");
//        }
//        List<Long> names=new ArrayList<>();
//        List<CompletableFuture<Void>> futures =new ArrayList<>();
//        for(String fileId:ids){
//            CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
//                try{
//                    System.out.println("线程开始执行");
//                    caffeineUtils.put("now", names);
//                    caffeineUtils.put(fileId+ CaffeineConstants.FILE_STATUS,ProgressConstants.TEN);
//                    extractData(fileId);
//                    System.out.println("线程开始执行");
//                }catch (Exception e){
//                    e.printStackTrace();
//                    throw new RuntimeException(e);
//                }
//            }, executor).thenApply((res)-> {
//                System.out.println("成功");
//                synchronized (names) {
//                    names.add(Thread.currentThread().threadId());
//                }
//                System.out.println(fileId + "11111111111111111111111111111111");
//                return asyncGovernData(fileId);
//            }).thenAccept((result)->{
//                System.out.println(fileId + "11111111111111111111111111111111");
//                caffeineUtils.put(fileId+CaffeineConstants.FILE_STATUS, ProgressConstants.HUNDRED);
//            }).exceptionally((throwable)->{
//                log.error("文件数据入库失败", throwable);
//                throwable.printStackTrace();
//                return null;
//            });
//            futures.add(future);
//        }
//        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
//        return Result.success();
//    }
//
//    private List<PoliceCenusEntity> asyncGovernData(String fileId){
//        // Service层或业务代码中调用
//        TreasureFileEntity treasureFile = treasureFileService.getOne(
//                new QueryWrapper<TreasureFileEntity>()
//                        .eq("file_id", fileId)
//        );
//        if(ObjectUtil.isNotNull(treasureFile)&&ObjectUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())){
//            InputStream inputstream=OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
//            PoliceCenusListener  listener=new PoliceCenusListener();
//
//            EasyExcel.read(inputstream,PoliceCenusEntity.class,listener)
//                    .headRowNumber(1)
//                    .sheet()
//                    .doRead();
//
//            List<PoliceCenusEntity> processedList=listener.getProcessedList();
//            Map<String,PoliceCenusEntity> duplicates=listener.getDuplicates();
//            List<PoliceCenusEntity> finalList = new ArrayList<>(processedList);
//            for(PoliceCenusEntity policeCenusEntity:processedList){
//                System.out.println("姓名："+policeCenusEntity.getName());
//                System.out.println("性别："+policeCenusEntity.getGender());
//                System.out.println("身份证号："+policeCenusEntity.getIdNumber());
//            }
//
//            if (!finalList.isEmpty()) {
//                saveBatch(finalList, 1000); // 分批次插入
//            }
//            return finalList;
//        }
//        return null;
//    }
//
//    private CompletableFuture<Void> extractData(String fileId) throws Exception {
//        Set<String> rule=Set.of("姓名", "性别", "身份证号", "民族", "出生日期","曾用名","籍贯","身高","职业","户籍地区划","籍贯国家",
//                "出生地企划","出生地国家/地区","兵役情况","死亡日期","文化程度","婚姻状况",
//                "户籍地", "人员状态", "从业单位","照片");
//        TreasureFileEntity treasureFile=treasureFileService.getById(fileId);
//        if(ObjectUtil.isNotNull(treasureFile)&&ObjectUtil.equals(treasureFile.getStatus(),TreasureFileStatusEnum.FILE_EXTRACTION_ING.getCode())){
//            InputStream inputstream=OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
//            HeaderCheckListener listener=new HeaderCheckListener(rule);
//            ExcelReader excelReader= EasyExcel.read(inputstream)
//                    .headRowNumber(1)
//                    .registerReadListener(listener)
//                    .build();
//            ReadSheet readSheet=EasyExcel.readSheet(0)
//                    .head(LinkedHashMap.class)
//                    .build();
//            excelReader.read(readSheet);
//            excelReader.finish();
//            if(!listener.getVaild()){
//                caffeineUtils.put(fileId+"_status",100);
//                treasureFile.setStatus(TreasureFileStatusEnum.FILE_EXTRACTION_FAILED.getCode());
//                treasureFile.setRemarks("提取失败22222");
//                treasureFileService.updateById(treasureFile);
//                throw new Exception("文件格式错误");
//            }
//            else{
//                caffeineUtils.put("head"+fileId,rule);
//                caffeineUtils.put(fileId+"_status",15);
//            }
//        }
//        return null;
//    }
//
//    private synchronized List<TreasureFileEntity> getInfo(TreasureFileEntity treasureFile) throws IOException {
//        Workbook workbook=null;
//        InputStream inputStream=null;
//        List<TreasureFileEntity> treasureFileEntities=new ArrayList<>();
//        try{
//            inputStream= OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
//
//            IOUtils.setByteArrayMaxOverride(271676592);
//
//            workbook= TransactionExcelUtils.getWorkbook(inputStream, treasureFile.getFileName());
//            int numberOdSheets=workbook.getNumberOfSheets();
//            //String fieldIdAll=snowflakeGenerator.next().toString();
//            for(int i=0;i<numberOdSheets;i++){
//                TreasureFileEntity treasureFileEntity=new TreasureFileEntity();
//                BeanUtil.copyProperties(treasureFile,treasureFileEntity);
//                //treasureFileEntity.set(fieldIdAll);
//                treasureFileEntity.setSheetNum(i);
//                treasureFileEntity.setSheetName(workbook.getSheetName(i));
//                treasureFileEntities.add(treasureFileEntity);
//            }
//        }finally {
//            inputStream.close();
//            if(ObjectUtil.isNotNull(workbook)){
//                workbook.close();
//            }
//        }
//        return treasureFileEntities;
//    }
//}
