package cn.szhg.schedule.grant.domain.constant;

import java.util.HashMap;
import java.util.Map;

public class DeptCustomCodeConstant {

    //        派驻监督管理一科
    public static String[] jgYkDeptIds = {
            "5301","5302","5305","5306","5320","5321","5340","5353","5354","5355"
    };
    //        派驻监督管理二科
    public static String[] jgEkDeptIds = {
            "5304","5307","5314","5317","5318","5319","5345","5348","5356","5357","5358"
    };
    public static String[] jgSkDeptIds = {
            "5303","5308","5309","5315","5316","5338","5341","5339","5352","5331"
    };




    public static Map<String, String> deptCustomCode = new HashMap<>();
    // todo:改枚举
    static {
        deptCustomCode.put("1911712104951566347", "5301");
        deptCustomCode.put("1911712104951566348", "5317");
        deptCustomCode.put("1911712104951566349", "5345");
        deptCustomCode.put("1911712104951566350", "5302");
        deptCustomCode.put("1911712104959954945", "5320");
        deptCustomCode.put("1911712104959954946", "5303");
        deptCustomCode.put("1911712104959954947", "5304,5349");
        deptCustomCode.put("1911712104959954948", "5316");
        deptCustomCode.put("1911712104959954949", "5354");
        deptCustomCode.put("1911712104959954950", "5348");
        deptCustomCode.put("1911712104959954951", "5331");
        deptCustomCode.put("1911712104959954952", "5353");
        deptCustomCode.put("1911712104959954953", "5314");
        deptCustomCode.put("1911712104964149249", "5318");
        deptCustomCode.put("1911712104964149250", "5305");
        deptCustomCode.put("1911712104964149251", "5340");
        deptCustomCode.put("1911712104964149252", "5307");
        deptCustomCode.put("1911712104964149253", "5355");
        deptCustomCode.put("1911712104964149254", "5356");
        deptCustomCode.put("1911712104964149255", "5319");
        deptCustomCode.put("1911712104968343554", "5309");
        deptCustomCode.put("1911712104968343555", "5306");
        deptCustomCode.put("1911712104968343556", "5321");
        deptCustomCode.put("1911712104968343557", "5352");
        deptCustomCode.put("1911712104968343558", "5357");
        deptCustomCode.put("1911712104968343559", "5358");
        deptCustomCode.put("1911712104968343560", "5308");
        deptCustomCode.put("1911712104968343561", "5339");
        deptCustomCode.put("1911712104968343562", "5341");
        deptCustomCode.put("1911712104968343563", "5338");
        deptCustomCode.put("1911712104968343564", "5315");
    }
}
