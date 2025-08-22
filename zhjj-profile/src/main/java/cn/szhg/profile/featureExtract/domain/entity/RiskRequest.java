package cn.szhg.profile.featureExtract.domain.entity;

import lombok.Data;

import java.time.LocalDate;

@Data
public class RiskRequest {
    private Integer model_type;
    private Integer topk;
    private String algorithm_type;
    private String xParam;
    private String yParam;
    private String zParam;
    private LocalDate beginTime;
    private LocalDate endTime;
}