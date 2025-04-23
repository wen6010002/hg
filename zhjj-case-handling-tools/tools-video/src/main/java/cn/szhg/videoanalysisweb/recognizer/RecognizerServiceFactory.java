package cn.szhg.videoanalysisweb.recognizer;

import cn.szhg.videoanalysisweb.recognizer.filter.ConfidenceFilter;
import cn.szhg.videoanalysisweb.recognizer.filter.FrameThreshFilter;
import cn.szhg.videoanalysisweb.recognizer.filter.ProblemPlateFilter;
import cn.szhg.videoanalysisweb.recognizer.modifier.GenerateTempVideoFileModifier;
import cn.szhg.videoanalysisweb.recognizer.modifier.GenerateVideoFrameURLModifier;
import cn.szhg.videoanalysisweb.recognizer.modifier.PlateNameModifier;
import cn.szhg.videoanalysisweb.recognizer.modifier.VideoFrameURLModifier;
import cn.szhg.videoanalysisweb.recognizer.module.PlateModule;
import cn.szhg.videoanalysisweb.recognizer.module.RecognizerModule;
import cn.szhg.videoanalysisweb.recognizer.module.SealModule;
import cn.szhg.videoanalysisweb.utils.SpringUtil;
import cn.szhg.videoanalysisweb.videoservice.service.FFmpegService;
import cn.szhg.videoanalysisweb.yolo.domain.Onnx;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

import static cn.szhg.videoanalysisweb.domain.constant.VideoPathOrDirConstants.*;

@Slf4j
@Component
public class RecognizerServiceFactory {


    // 帧数阈值
    private static final Integer FRAME_THRESH = 30;
    // 车牌置信度阈值
    public static final Double CONFIDENCE_THRESH = 0.75;

    private static final DefaultRecognizerServiceImpl DefaultRecognizerServiceImpl = new DefaultRecognizerServiceImpl();

    private static RecognizerService PlateRecognizerServiceImpl;

    private static RecognizerService SealRecognizerServiceImpl;


    @Autowired
    public void setPlateRecognizerServiceImpl(FFmpegService ffmpegServiceImpl) {
        if (PlateRecognizerServiceImpl != null) {
            return;
        }
        // 车牌识别服务
        RecognizerService PlateRecognizerServiceImpl = new DefaultRecognizerServiceImpl();
        //1. 初始化识别模块
        List<RecognizerModule> recognizerModules = new ArrayList<>();
        recognizerModules.add(new PlateModule());
        PlateRecognizerServiceImpl.init(recognizerModules);
        //2. 初始化过滤器
        PlateRecognizerServiceImpl.addResultFilter(new FrameThreshFilter(FRAME_THRESH));
        PlateRecognizerServiceImpl.addResultFilter(new ConfidenceFilter(CONFIDENCE_THRESH));
        PlateRecognizerServiceImpl.addResultFilter(new ProblemPlateFilter());
        //3. 初始化修改器
        PlateRecognizerServiceImpl.addResultModifier(new PlateNameModifier());
        PlateRecognizerServiceImpl.addResultModifier(new GenerateVideoFrameURLModifier(IMAGE_DIR));
        PlateRecognizerServiceImpl.addResultModifier(new VideoFrameURLModifier(PLATE_URL_PATH));
        PlateRecognizerServiceImpl.addResultModifier(new GenerateTempVideoFileModifier(VIDEO_TEMP_DIR, ffmpegServiceImpl));
        RecognizerServiceFactory.PlateRecognizerServiceImpl = PlateRecognizerServiceImpl;
    }

    @Autowired
    public void setSealRecognizerServiceImpl(Onnx onnx, FFmpegService ffmpegServiceImpl) {
        if (SealRecognizerServiceImpl != null) {
            return;
        }
        // 印章识别服务
        RecognizerService SealRecognizerServiceImpl = new DefaultRecognizerServiceImpl();
        List<RecognizerModule> sealRecognizerModules = new ArrayList<>();
        sealRecognizerModules.add(new SealModule(onnx, IMAGE_DIR));
        SealRecognizerServiceImpl.init(sealRecognizerModules);
        //2. 初始化过滤器
        SealRecognizerServiceImpl.addResultFilter(new FrameThreshFilter(FRAME_THRESH));
        SealRecognizerServiceImpl.addResultFilter(new ConfidenceFilter(CONFIDENCE_THRESH));
        //3. 初始化修改器
        SealRecognizerServiceImpl.addResultModifier(new VideoFrameURLModifier(PLATE_URL_PATH));
        SealRecognizerServiceImpl.addResultModifier(new GenerateTempVideoFileModifier(VIDEO_TEMP_DIR, ffmpegServiceImpl));
        RecognizerServiceFactory.SealRecognizerServiceImpl = SealRecognizerServiceImpl;
    }


    public static RecognizerService getRecognizerService(String type) {
        return switch (type) {
            case "plate" -> PlateRecognizerServiceImpl;
            case "seal" -> SealRecognizerServiceImpl;
            default -> {
                log.error("未找到对应的识别服务");
                yield DefaultRecognizerServiceImpl;
            }
        };
    }


}
