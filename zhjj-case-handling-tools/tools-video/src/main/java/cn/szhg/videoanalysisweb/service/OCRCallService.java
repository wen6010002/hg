package cn.szhg.videoanalysisweb.service;

import cn.szhg.videoanalysisweb.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.entity.TreasureVideoEntity;

public interface OCRCallService {


   void analysisVideo(TreasureVideoEntity videoEntity);

//   void launchOCR(TreasureVideoEntity videoEntity) throws Exception;

//   LegaVideoClipEntity processPlate(String plate, String videoPath, String frameRate, String videoId, String caseId) throws Exception;
}
