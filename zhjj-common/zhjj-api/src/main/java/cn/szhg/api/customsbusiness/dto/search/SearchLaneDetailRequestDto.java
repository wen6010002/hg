package cn.szhg.api.customsbusiness.dto.search;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchLaneDetailRequestDto {

    private String customsName;

    private String lisenceNo;

    private String inspectNo;

    private String startTime;

    private String endTime;

    private String inspectionuserFirst;

    private String inspectionuserSecond;

    private String chief;

    private String flag;

    private String opinion;

    private String inspectionResult;

    private String dutyDept;
}
