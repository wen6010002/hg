package cn.szhg.schedule.dttnotice.domain.entity;

import lombok.Data;

import java.io.Serializable;
/**
 * @author： 李翀
 */
@Data
public class PageReq implements Serializable {
    private Long pageNo;
    private Long pageSize;
}
