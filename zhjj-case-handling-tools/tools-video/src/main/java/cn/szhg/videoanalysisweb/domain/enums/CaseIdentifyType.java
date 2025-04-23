package cn.szhg.videoanalysisweb.domain.enums;

import cn.szhg.videoanalysisweb.recognizer.module.PlateModule;
import cn.szhg.videoanalysisweb.recognizer.module.RecognizerModule;
import cn.szhg.videoanalysisweb.recognizer.module.SealModule;
import lombok.Getter;

/**
 * 视频枚举类型
 */
@Getter
public enum CaseIdentifyType {
    /**
     * 车牌识别
     */
    PLATE("plate", "车牌"),
    /**
     * 印章识别
     */
    SEAL("seal", "印章"),
    ;
    private final String type;
    private final String desc;
    CaseIdentifyType(String type, String desc) {
        this.type = type;
        this.desc = desc;
    }
    public static CaseIdentifyType getByType(String type) {
        for (CaseIdentifyType caseIdentifyType : CaseIdentifyType.values()) {
            if (caseIdentifyType.getType().equals(type)) {
                return caseIdentifyType;
            }
        }
        return null;
    }
    public static CaseIdentifyType getByDesc(String desc) {
        for (CaseIdentifyType caseIdentifyType : CaseIdentifyType.values()) {
            if (caseIdentifyType.getDesc().equals(desc)) {
                return caseIdentifyType;
            }
        }
        return null;
    }
}
