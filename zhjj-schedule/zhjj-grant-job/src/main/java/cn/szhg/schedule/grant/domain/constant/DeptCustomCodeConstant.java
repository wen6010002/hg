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
        deptCustomCode.put("1912039923511967748", "5301");
        deptCustomCode.put("1912039923511967749", "5317");
        deptCustomCode.put("1912039923511967750", "5345");
        deptCustomCode.put("1912039923511967751", "5302");
        deptCustomCode.put("1912039923516162049", "5320");
        deptCustomCode.put("1912039923516162050", "5303");
        deptCustomCode.put("1912039923516162051", "5304,5349");
        deptCustomCode.put("1912039923516162052", "5316");
        deptCustomCode.put("1912039923516162053", "5354");
        deptCustomCode.put("1912039923516162054", "5348");
        deptCustomCode.put("1912039923516162055", "5331");
        deptCustomCode.put("1912039923520356353", "5353");
        deptCustomCode.put("1912039923520356354", "5314");
        deptCustomCode.put("1912039923520356355", "5318");
        deptCustomCode.put("1912039923520356356", "5305");
        deptCustomCode.put("1912039923520356357", "5340");
        deptCustomCode.put("1912039923520356358", "5307");
        deptCustomCode.put("1912039923520356359", "5355");
        deptCustomCode.put("1912039923520356360", "5356");
        deptCustomCode.put("1912039923520356361", "5319");
        deptCustomCode.put("1912039923520356362", "5309");
        deptCustomCode.put("1912039923524550658", "5306");
        deptCustomCode.put("1912039923524550659", "5321");
        deptCustomCode.put("1912039923524550660", "5352");
        deptCustomCode.put("1912039923524550661", "5357");
        deptCustomCode.put("1912039923524550662", "5358");
        deptCustomCode.put("1912039923524550663", "5308");
        deptCustomCode.put("1912039923524550664", "5339");
        deptCustomCode.put("1912039923524550665", "5341");
        deptCustomCode.put("1912039923524550666", "5338");
        deptCustomCode.put("1912039923524550667", "5315");
    }
}
