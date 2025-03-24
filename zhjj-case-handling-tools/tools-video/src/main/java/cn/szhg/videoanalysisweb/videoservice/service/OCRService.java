package cn.szhg.videoanalysisweb.videoservice.service;

public interface OCRService {
    void launchOCR(String videoPath, String frameRate, String videoId, String taskId);
}
