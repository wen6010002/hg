package cn.szhg.profile.featureExtract.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum XParamType {
    经营单位("TRADE_CO", "TRADE_NAME"),
    货主单位("OWNER_CODE", "OWNER_NAME"),
    申报单位("AGENT_CODE", "AGENT_NAME"),
    车辆("VE_LICENSE_NO", "VE_LICENSE_NO"),
    司机("DRIVER_ID", "DRIVER_NAME");

    private final String codeField;
    private final String nameField;
}