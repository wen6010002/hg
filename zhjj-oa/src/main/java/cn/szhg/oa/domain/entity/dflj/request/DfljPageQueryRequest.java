package cn.szhg.oa.domain.entity.dflj.request;

import cn.szhg.base.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * 档案流转表分页查询请求
 * @author system
 * @since 2025-08-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DfljPageQueryRequest extends PageRequest {

    /**
     * 创建时间
     */
    private LocalDate createTimeStart;



    /**
     * 结束时间
     */
    private LocalDate createTimeEnd;


    /**
     * 来函单位
     */
    private String appDeptName;




    /**
     * 审核对象
     */
    private String auditName;


    /**
     * 办理状态
     */
    private String state;



    /**
     * 回复函号
     */
    private String profileNumber;

    /**
     * 创建时间
     */
    private LocalDate callBackTimeStart;



    /**
     * 结束时间
     */
    private LocalDate callBackTimeEnd;


}
