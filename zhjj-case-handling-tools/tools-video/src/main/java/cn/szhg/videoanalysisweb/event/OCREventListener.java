package cn.szhg.videoanalysisweb.event;//package com.szhg.videoanalysisweb.event;
//
//import com.szhg.videoanalysisweb.entity.OCRParamEntity;
//
//import com.szhg.videoanalysisweb.videoservice.service.OCRService;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.logging.log4j.spi.StandardLevel;
//import org.springframework.context.ApplicationListener;
//import org.springframework.stereotype.Component;
//
//@Component
//@Slf4j
//@RequiredArgsConstructor
//public class OCREventListener implements ApplicationListener<OCREvent> {
//
//    private final OCRService ocrService;
//    @Override
//    public void onApplicationEvent(OCREvent event) {
//        OCRParamEntity message = event.getMessage();
//        log.info("启动OCR：{} {} {} {}",
//                message.getVideoPath(), message.getVideoId(),
//                message.getTaskId(), message.getFrameRate());
//
//        // test code
//        try {
//            log.info("开始睡觉！");
//            Thread.sleep(10000);
//            log.info("嗝，睡醒了");
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//    }
//}
