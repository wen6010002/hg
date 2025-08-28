package cn.szhg.api.customsbusiness.vo.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * todo
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchLaneDetailVo implements Serializable {

    /**
     * 关区名称
     */
    private String divisionname;

    /**
     * 进出境标志
     */
    private String flag;

    /**
     * 查验科室
     */
    private String departmentname;

    /**
     * 车牌
     */
    private String domesticLisenceNo;

    /**
     * 查验任务单号
     */
    private String inspectioninfono;
    /**
     * 进出境时间
     */
    private String iETime;

    /**
     * 处理意见
     */
    private String opinion;

    /**
     * 查验结果
     */
    private String inspectionresult;

    /**
     * 查验人员1
     */
    //todo 向数据库新加的，类似与之前的拼起来，需要知道逻辑
    private String inspectionuserFirst;

    /**
     * 查验人员2
     */
    //todo 向数据库新加的，类似与之前的拼起来，需要知道逻辑
    private String inspectionuserSecond;

    /**
     * 审批科长
     */
    //todo 数据库里面没有，检查是否需要删除
    private String chief;


}
