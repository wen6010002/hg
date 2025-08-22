package cn.szhg.profile.featureExtract.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@AllArgsConstructor
public enum IEPort {
    出口("E"),
    进口("I");

    private final String code;

    public static IEPort fromString(String str) {
        for (IEPort port : values()) {
            if (port.name().equals(str) || port.code.equals(str)) {
                return port;
            }
        }
        throw new IllegalArgumentException("无效的进出口类型: " + str);
    }
}