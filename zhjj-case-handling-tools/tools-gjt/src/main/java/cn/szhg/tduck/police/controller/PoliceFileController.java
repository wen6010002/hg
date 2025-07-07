//package cn.szhg.tduck.police.controller;
//
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.police.service.PoliceCenusService;
//import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.IOException;
//import java.util.List;
//
//@RestController
//@RequestMapping("/police/file")
//public class PoliceFileController {
//
//    @Autowired
//    private PoliceCenusService policeCenusService;
//    @PostMapping("/upload")
//    public Result<?> uploadFile(@RequestParam("file") MultipartFile []files,@RequestParam("caseId") String caseID){
//        try{
//            return policeCenusService.uploadFile(files,caseID);
//        }catch (IOException e){
//            return Result.failed("上传失败异常，请联系管理员");
//        }
//    }
//
//    public Result<?> ExtractAndSavedata(@RequestBody List<TreasureFileEntity> fileList){
//       try{
//           return policeCenusService.ExtractAndSavedata(fileList);
//       }catch(Exception e){
//           return Result.failed("数据提取失败，请联系管理员");
//       }
//    }
//
//}
