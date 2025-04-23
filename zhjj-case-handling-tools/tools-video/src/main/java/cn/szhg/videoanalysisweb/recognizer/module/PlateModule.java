package cn.szhg.videoanalysisweb.recognizer.module;

import cn.hutool.core.date.StopWatch;
import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.domain.enums.CaseIdentifyType;
import cn.szhg.videoanalysisweb.utils.DateTimeValidator;
import cn.szhg.videoanalysisweb.utils.LM;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
public class PlateModule implements RecognizerModule {


    @Override
    public List<LegaVideoClipEntity> recognize(String videoPath, Integer speed, double frameRate) {
        LM mylm = new LM();
        StopWatch watch = new StopWatch();
        watch.start();
        String platesResult = mylm.analysisPlate(videoPath, String.valueOf(speed));
        watch.stop();
        String[] platesStr = platesResult.split(";");
        log.info("车牌识别结果如下：耗时{}s", watch.getTotalTimeSeconds());
        for (String s : platesStr) {
            System.out.println(s);
        }
        // 封装返回结果
        return Arrays.stream(platesStr).filter(plate -> plate != null && !plate.isEmpty()).map(plateResult -> {
            String[] info = plateResult.split(",");
            if (info.length < 14) {
                log.warn("车牌信息不完整: {}", plateResult);
                return null;
            }

            // 创建 LegaVideoClipEntity 对象并设置属性
            return new LegaVideoClipEntity()
                    .setStartFrame(DateTimeValidator.secondsConvertToTime((int)(Integer.parseInt(info[0])/frameRate)))
                    .setEndFrame(DateTimeValidator.secondsConvertToTime((int)(Integer.parseInt(info[1])/frameRate)))
                    .setPlate(info[2])
                    .setConfidence(info[3])
                    .setColor(info[4])
                    .setLabel(info[5])
                    .setPoint1_x(info[6])
                    .setPoint1_y(info[7])
                    .setPoint2_x(info[8])
                    .setPoint2_y(info[8])
                    .setPoint3_x(info[10])
                    .setPoint3_y(info[11])
                    .setPoint4_x(info[12])
                    .setPoint4_y(info[13])
                    .setType(CaseIdentifyType.PLATE.getType())
                    .setSomething(CaseIdentifyType.PLATE.getDesc());
        }).collect(Collectors.toCollection(ArrayList::new));
    }

    public String getName() {
        return "车牌";
    }
}
