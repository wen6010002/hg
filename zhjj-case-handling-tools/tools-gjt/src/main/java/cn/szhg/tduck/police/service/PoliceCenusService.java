//package cn.szhg.tduck.police.service;
//
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.police.entity.PoliceCenusEntity;
//import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
//import com.baomidou.mybatisplus.extension.service.IService;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.IOException;
//import java.util.List;
//
//public interface PoliceCenusService extends IService<PoliceCenusEntity> {
//    Result<?> uploadFile(MultipartFile[] files,String caseId) throws IOException;
//
//    Result<?> ExtractAndSavedata(List<TreasureFileEntity> fileList);
//}
