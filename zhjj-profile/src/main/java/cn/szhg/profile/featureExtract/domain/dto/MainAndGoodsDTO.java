package cn.szhg.profile.featureExtract.domain.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class MainAndGoodsDTO {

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


    private String year;
    private String month;
    private String time;
    private String gNo;
    private Long inspecNum;
    private Long veriNum;
    private Double veriRate;
}