package cn.szhg.profile.featureExtract.domain.dto;// dto/InspectionResultDTO.java
import lombok.Data;
import java.util.List;

@Data
public class InspectionResultDTO {
    private List<List<String>> dataSet;
    private List<String> xAxis;
    private List<String> yAxis;
    private List<String> zAxis;
    private Long maxNum;

    private List<String> pName;
}