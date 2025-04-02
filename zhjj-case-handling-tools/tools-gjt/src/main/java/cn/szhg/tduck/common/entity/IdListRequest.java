package cn.szhg.tduck.common.entity;

import lombok.Data;

import java.util.List;

/**
 * @author : tduck
 * @description : ID列表请求
 * @create :  2022/06/07 13:20
 **/
@Data
public class IdListRequest {

    private List<String> ids;
}
