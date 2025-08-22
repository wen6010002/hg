package cn.szhg.profile.featureExtract.domain.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ExaminationDataDTO {
    private String entryId;
    private String procEr;
    private LocalDate pTime;
    private String ieFlag;
    private String xCode;
    private String xName;

    private String time;
    private Long resTotal;
}
