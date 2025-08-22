package cn.szhg.profile.featureExtract.domain.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class InspectionDataDTO {
    private LocalDate pTime;
    private String xCode;
    private String xName;
    private String manResultTotal;
    private String pCode;
    private String pName;
    private String entryId;
    private String district;
    private String iEFlag;
    private String pDept;
    private String gName;
    private String codeTs;
    private String gNo;

    private Long resTotal;
    private String time;
}