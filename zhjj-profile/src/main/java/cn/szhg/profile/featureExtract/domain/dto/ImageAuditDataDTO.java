package cn.szhg.profile.featureExtract.domain.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ImageAuditDataDTO {
    private LocalDate pTime;
    private String xCode;
    private String xName;
    private String pCode;
    private String entryId;
    private String checkFirstResult;
    private String checkSecondResult;
    private String checkChiefResult;
    private String iEFlag;
    private String gName;
    private String codeTs;

    private String time;
    private String gNo;
    private Long audiNum;
    private Long audiErrorNum;
    private Double audiRate;
}
