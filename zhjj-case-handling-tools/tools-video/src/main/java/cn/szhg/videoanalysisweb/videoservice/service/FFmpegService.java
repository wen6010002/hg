package cn.szhg.videoanalysisweb.videoservice.service;

public interface FFmpegService {

    int getFrameNumber(String filePath);

    double getFrameRate(String filePath);
}
