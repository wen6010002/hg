package cn.szhg.videoanalysisweb.recognizer;

import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.domain.enums.CaseIdentifyType;
import cn.szhg.videoanalysisweb.recognizer.filter.ResultFilter;
import cn.szhg.videoanalysisweb.recognizer.modifier.ResultModifier;
import cn.szhg.videoanalysisweb.recognizer.module.RecognizerModule;

import java.util.List;

public interface RecognizerService {

    /**
     * 识别视频
     *
     * @param videoPath 视频路径
     * @param speed     识别速度
     * @param frameRate 帧率
     * @return 识别结果
     */
    List<LegaVideoClipEntity> analysis(String videoPath, Integer speed, double frameRate, String caseId);

    /**
     * 初始化模型识别结果
     *
     * @param recognizerModules 识别类型
     */
    void init(List<RecognizerModule> recognizerModules);

    /**
     * 添加识别结果过滤器
     *
     * @param filter 过滤器
     */
    void addResultFilter(ResultFilter filter);

    /**
     * 添加识别结果修改器
     *
     * @param modifier 修改器
     */
    void addResultModifier(ResultModifier modifier);


}
