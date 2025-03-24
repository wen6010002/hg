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
        deptCustomCode.put("7b77a71f46289809445016ea56318007", "5301");
        deptCustomCode.put("7b8440da93fbba284550400b7b9a10dc", "5317");
        deptCustomCode.put("74898f676142ad4b4ffded71dc69f100", "5345");
        deptCustomCode.put("c162d6b2cf29b24744be6a7627af4eda", "5302");
        deptCustomCode.put("61e947784701afa543b632fbe81c2741", "5320");
        deptCustomCode.put("37736d7e3bd2b9a34372be094ee25d4c", "5303");
        deptCustomCode.put("8cabf394b64baf434272bded51822e33", "5304,5349");
        deptCustomCode.put("dc29126d2d9fb7b64d8da21134563c9d", "5316");
        deptCustomCode.put("0e68cab9eda884144d2374db15f58194", "5354");
        deptCustomCode.put("a6547fb844488eaf4d7a7d33a8f88c88", "5348");
        deptCustomCode.put("c694eea6c413874848f0fef352e9a37d", "5331");
        deptCustomCode.put("91ef0d411d11ab6441cda19ced1ab2c8", "5353");
        deptCustomCode.put("84b26e86797fb0ff4c004f37f0396651", "5314");
        deptCustomCode.put("9f0528ad67bba03c4a25eeafa7f6ea87", "5318");
        deptCustomCode.put("ab17d39f95ba9b4f4eac4bbfe77d9039", "5305");
        deptCustomCode.put("0bd3de03f5e8a5c24440507cf6947bb6", "5340");
        deptCustomCode.put("e1d3fe97f661b0744cd023d1f129180b", "5307");
        deptCustomCode.put("426a50b26d5481fa45d0d24258d163d1", "5355");
        deptCustomCode.put("0ca64b4bd9959fe44430ca7d8cc9e3f6", "5356");
        deptCustomCode.put("fd7f71a1bb5785664af6732ace36a0c5", "5319");
        deptCustomCode.put("4d5466b8a4b7b72b457eafa366028bcc", "5309");
        deptCustomCode.put("1294e0bf5943aa39454c15107ebf4b77", "5306");
        deptCustomCode.put("fad23b07b82a8ab6481f65e4a5c00a79", "5321");
        deptCustomCode.put("301c366ede4bab344893291496e6ad71", "5352");
        deptCustomCode.put("c2e0fee28d5fa05540523df9954d004b", "5357");
        deptCustomCode.put("dc586571c795b8cf41a28f6972644579", "5358");
        deptCustomCode.put("bb148b3e6597945047865c021490a03b", "5308");
        deptCustomCode.put("a464ee4ffd238788462e013178c5a26b", "5339");
        deptCustomCode.put("ed19d50f2992b8a5466cc8da943ffb28", "5341");
        deptCustomCode.put("74e38e60c3f1928e48371e711ef0d89c", "5338");
        deptCustomCode.put("3bd4ba41d9dea3b741fb23cf4dd6c8ae", "5315");
    }
}
