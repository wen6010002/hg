package cn.szhg.videoanalysisweb.videoservice.service.impl;


//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;


import cn.szhg.videoanalysisweb.videoservice.service.OCRService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OCRServiceImpl implements OCRService {
    static {
//        URL url = ClassLoader.getSystemResource("dll/ocr.dll");
//        log.info("load ddl:{}", url.getPath());
//        System.load(url.getPath());
    }
    public native void launchOCR(String videoPath, String frameRate, String videoId, String taskId);
}
