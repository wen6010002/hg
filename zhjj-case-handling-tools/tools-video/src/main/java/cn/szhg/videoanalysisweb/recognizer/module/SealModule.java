package cn.szhg.videoanalysisweb.recognizer.module;

import ai.onnxruntime.OrtException;
import cn.hutool.core.io.FileUtil;
import cn.szhg.videoanalysisweb.domain.constant.VideoModuleConstant;
import cn.szhg.videoanalysisweb.domain.entity.LegaVideoClipEntity;
import cn.szhg.videoanalysisweb.domain.enums.CaseIdentifyType;
import cn.szhg.videoanalysisweb.recognizer.context.VideoConfigurationContext;
import cn.szhg.videoanalysisweb.utils.DateTimeValidator;
import cn.szhg.videoanalysisweb.yolo.domain.Onnx;
import cn.szhg.videoanalysisweb.yolo.out.VideoOutput;
import org.apache.commons.lang3.StringUtils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;


public class SealModule implements RecognizerModule {

    private Onnx onnx;

    private String uploadDir;

    private String module;

    public SealModule(Onnx onnx, String uploadDir, String module) {
        this.onnx = onnx;
        this.uploadDir = uploadDir;
        this.module = module;
        if (!FileUtil.exist(uploadDir + '/'+ module)) {
            FileUtil.mkdir(uploadDir + '/' + module);
        }
    }

    @Override
    public List<LegaVideoClipEntity> recognize(String videoPath, Integer speed, double frameRate) {
        try {
            List<LegaVideoClipEntity> cliplist = new ArrayList<>();
            //在caseId下生成seal图像
            String caseId = VideoConfigurationContext.getConfiguration().getCaseId();
            String dirPath = uploadDir + '/' + module + '/' + caseId;
            FileUtil.mkdir(dirPath);
            List<VideoOutput> outputs = onnx.readVideo(videoPath, speed, (int) frameRate, dirPath);
            for (VideoOutput output : outputs) {
                LegaVideoClipEntity legaVideoClipEntity = new LegaVideoClipEntity();
                legaVideoClipEntity
                        .setStartFrame(DateTimeValidator.secondsConvertToTime((int) (output.getStartFrame() / frameRate)))
                        .setEndFrame(DateTimeValidator.secondsConvertToTime((int) (output.getEndFrame() / frameRate)))
                        .setStartFrameUrl(output.getStartFrameUrl())
                        .setEndFrameUrl(output.getEndFrameUrl())
                        .setConfidence(String.valueOf(output.getConfidence()))
                        .setType(CaseIdentifyType.SEAL.getType())
                        .setSomething(CaseIdentifyType.SEAL.getDesc());
                cliplist.add(legaVideoClipEntity);
            }
            return cliplist;
        } catch (OrtException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public String getName() {
        return "印章";
    }
}
