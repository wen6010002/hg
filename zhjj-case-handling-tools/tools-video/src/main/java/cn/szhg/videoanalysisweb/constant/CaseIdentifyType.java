package cn.szhg.videoanalysisweb.constant;

import lombok.Getter;

/**
 * 视频枚举类型
 */
@Getter
public enum CaseIdentifyType {
    /**
     * 车牌识别
     */
    PLATE("plate", "车牌识别"),
    /**
     * 印章识别
     */
    SEAL("seal", "印章识别"),
    ;
    private final String type;
    private final String desc;
    CaseIdentifyType(String type, String desc) {
        this.type = type;
        this.desc = desc;
    }
}
