package cn.szhg.videoanalysisweb.event;//package com.szhg.videoanalysisweb.event;
//
//import com.szhg.videoanalysisweb.entity.OCRParamEntity;
//import lombok.RequiredArgsConstructor;
//import org.springframework.context.ApplicationEventPublisher;
//import org.springframework.stereotype.Component;
//
//
//@Component
//@RequiredArgsConstructor
//public class OCREventPublisher {
//    private final ApplicationEventPublisher applicationEventPublisher;
//
//    public void publishEvent(OCRParamEntity message) {
//        OCREvent ocrEvent = new OCREvent(this, message);
//        applicationEventPublisher.publishEvent(ocrEvent);
//    }
//}
