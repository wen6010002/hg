package cn.szhg.tduck.system.request;


import cn.szhg.tduck.common.entity.IdListRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author : tduck
 * @description :
 * @create :  2022/06/07 13:31
 **/
@Data
@EqualsAndHashCode(callSuper = false)
public class DeptPostRequest {

    @Data
    public static class Setting extends IdListRequest {

        private String deptId;

    }

}
