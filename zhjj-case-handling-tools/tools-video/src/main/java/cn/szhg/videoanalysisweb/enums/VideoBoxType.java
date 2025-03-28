package cn.szhg.videoanalysisweb.enums;

import lombok.Getter;

@Getter
public enum VideoBoxType {
    DATE_TIME("dateTime","日期"),

    LOCATION( "location","地点");
    private final String value;
    private final String desc;
    VideoBoxType(String value, String desc) {
        this.value = value;
        this.desc = desc;
    }


}
