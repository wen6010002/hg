package cn.szhg.videoanalysisweb.recognizer;

import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.recognizer.context.VideoConfiguration;
import cn.szhg.videoanalysisweb.recognizer.context.VideoConfigurationContext;
import cn.szhg.videoanalysisweb.recognizer.filter.ResultFilter;
import cn.szhg.videoanalysisweb.recognizer.modifier.ResultModifier;
import cn.szhg.videoanalysisweb.recognizer.module.RecognizerModule;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class DefaultRecognizerServiceImpl implements RecognizerService {

    private List<ResultFilter> resultFilters = new ArrayList<>();

    private List<ResultModifier> resultModifiers = new ArrayList<>();

    private List<RecognizerModule> recognizerModules = new ArrayList<>();

    @Override
    public List<LegaVideoClipEntity> analysis(String videoPath, Integer speed, double frameRate, String caseId) {
        try {
            //1. 设置当前视频配置信息
            VideoConfigurationContext.setCurrentVideoConfiguration(new VideoConfiguration(videoPath, speed, frameRate, caseId));
            //2. 识别视频
            List<LegaVideoClipEntity> result = new ArrayList<>();
            // 2.1获取识别结果
            for (RecognizerModule recognizerModule : recognizerModules) {
                List<LegaVideoClipEntity> recognizerResult = recognizerModule.recognize(videoPath, speed, frameRate);
                result = merge(result, recognizerResult);
            }
            // 2.2过滤识别结果
            for (ResultFilter resultFilter : resultFilters) {
                int size1 = result.size();
                result = resultFilter.filter(result);
                log.info("[{}]识别结果过滤前：{}，过滤后：{}", resultFilter.getName(), size1, result.size());
            }
            // 2.3修改识别结果
            for (ResultModifier resultModifier : resultModifiers) {
                log.info("[{}]:开始修改", resultModifier.getName());
                result = resultModifier.modify(result);
            }
            return result;
        } finally {
            // 3. 清除当前视频配置信息
            VideoConfigurationContext.removeConfiguration();
        }
    }

    private List<LegaVideoClipEntity> merge(List<LegaVideoClipEntity> list1, List<LegaVideoClipEntity> list2) {
        int i = 0, j = 0;
        List<LegaVideoClipEntity> result = new ArrayList<>();
        while (i < list1.size() && j < list2.size()) {
            LegaVideoClipEntity clip1 = list1.get(i);
            LegaVideoClipEntity clip2 = list2.get(j);
            if (Integer.parseInt(clip1.getStartFrame()) < Integer.parseInt(clip2.getStartFrame())) {
                result.add(clip1);
                i++;
            } else {
                result.add(clip2);
                j++;
            }
        }
        while (i < list1.size()) {
            result.add(list1.get(i));
            i++;
        }
        while (j < list2.size()) {
            result.add(list2.get(j));
            j++;
        }
        return result;
    }

    @Override
    public void init(List<RecognizerModule> recognizerModules) {
        this.recognizerModules = recognizerModules;

    }


    @Override
    public void addResultFilter(ResultFilter filter) {
        resultFilters.add(filter);
    }

    @Override
    public void addResultModifier(ResultModifier modifier) {
        resultModifiers.add(modifier);
    }


}
