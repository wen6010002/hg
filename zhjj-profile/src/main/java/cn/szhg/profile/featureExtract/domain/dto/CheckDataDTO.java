package cn.szhg.profile.featureExtract.domain.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CheckDataDTO {
    private String pCode;
    private LocalDate pTime;
    private String entryId;
    private String checkFirstResult;
    private String checkSecondResult;
    private String checkChiefResult;
    private String ieFlag;
    private String gName;
    private String codeTs;

    private String time;
    private String gNo;
    private Long resTotal;
}