package cn.szhg.smartbrain.modeling.entity.constants;

import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;

import java.util.List;

public class CustomsConstants {
    // 定义海关代码列表为静态常量
    public static final List<String> CUSTOMS_CODE_LIST = List.of(
            "5301", "5303", "5304", "5306", "5303", "5308", "5309", "5314", "5315", "5316", "5317",
            "5319", "5320", "5321", "5338", "5339", "5341", "5345", "5348", "5349", "5352", "5354", "5356", "5357",
            "5358", "5302", "5305", "5318", "5355", "5307", "5340", "5353", "5303zyj"
    );
    public static List<String> getCustomsCodeList() {
        return CUSTOMS_CODE_LIST;
    }


    // 定义未处理
    public static final List<String> UNACTIVELIST = List.of(
           "未处理","重点关注","撤回","暂存"
    );
    public static List<String> getUnActiveList() {
        return UNACTIVELIST;
    }

    // 定义已处理
    public static final List<String> REACTIVELIST = List.of(
        "已处理","转核实"
    );
    public static List<String> getReActiveList() {
        return REACTIVELIST;
    }
}

