package cn.szhg.tduck.system.request;

import lombok.Data;

import java.util.List;

/**
 * DeptCustomRequest
 *
 * @author WuChaoRun
 * @createTime 2023/3/20 10:20:55
 */
@Data
public class DeptUnitRequest {
    String deptId;
    List<String> unitIds;
}
