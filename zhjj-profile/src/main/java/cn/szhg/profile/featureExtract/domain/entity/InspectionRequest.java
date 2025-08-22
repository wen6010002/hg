package cn.szhg.profile.featureExtract.domain.entity;// dto/InspectionRequest.java
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class InspectionRequest {
    @JsonProperty("IE_port")
    private String IE_port;
    @JsonProperty("person")
    private String person;
    @JsonProperty("person_type")
    private String person_type;
    @JsonProperty("result_type")
    private String result_type;
    @JsonProperty("xParam")
    private String xParam;
    @JsonProperty("goods_prefix")
    private Integer goods_prefix;
    @JsonProperty("district")
    private String district;
    @JsonProperty("depart")
    private String depart;
    @JsonProperty("agg_time_size")
    private String agg_time_size; // day/month
    @JsonProperty("filter_discrete")
    private Integer filter_discrete;

    // 动态字段（Java 层注入）
    private String xCode;
    private String xName;
    private String pCode;
    private String pName;
    private String pTime;
    private String pDeptCode;
    private String pDeptName;
    private String pResult;

    private String nextYear;
    private List<String> entryIds;

    private LocalDate beginTime;
    private LocalDate endTime;
}