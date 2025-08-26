package cn.szhg.profile.featureExtract.domain.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AuditCapabilityDataDTO {
    private String entryId;
    private String procEr;
    private LocalDate pTime;
    private String xCode;
    private String xName;
    private String iEFlag;
    private String gName;
    private String codeTs;

    private String time;
    private String gNo;
    private Long examNum;
}
