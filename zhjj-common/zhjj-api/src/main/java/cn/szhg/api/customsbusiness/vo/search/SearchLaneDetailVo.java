package cn.szhg.api.customsbusiness.vo.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchLaneDetailVo {

    private String divisionname;

    private String flag;

    private String departmentname;

    private String domesticLisenceNo;

    private String inspectioninfono;

    private String iETime;

    private String opinion;

    private String inspectionresult;

    //todo 向数据库新加的，类似与之前的拼起来，需要知道逻辑
    private String inspectionuserFirst;

    //todo 向数据库新加的，类似与之前的拼起来，需要知道逻辑
    private String inspectionuserSecond;

    //todo 数据库里面没有，检查是否需要删除
    private String chief;


}
