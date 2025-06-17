package cn.szhg.api.customsbusiness.dto.search;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchMachineDetailRequestDto {

    /** 报关单号 */
    private String entryId;

    /**查验开始时间*/
    private String startTime;

    /**查验结束时间*/
    private String endTime;

    /** 经营单位 */
    private String tradeName;

    /** 申报单位 */
    private String agentName;

    /** 货主单位 */
    private String ownerName;


}
