package cn.szhg.oa.domain.entity.jdgz.request;

import cn.szhg.base.request.BaseRequest;
import cn.szhg.base.request.PageRequest;
import groovy.transform.EqualsAndHashCode;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 规范性文件分页查询请求参数类
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class NormativeFilePageRequest extends PageRequest {


    /**
     * 文件标题
     */
    private String title;

    /**
     * 文件文号
     */
    private String fileNo;

    /**
     * 文件等级
     */
    private String level;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;
}
