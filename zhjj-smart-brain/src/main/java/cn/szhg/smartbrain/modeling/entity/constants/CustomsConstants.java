package cn.szhg.smartbrain.modeling.entity.constants;


import java.util.List;

public interface CustomsConstants {
    // 定义海关代码列表为静态常量
    List<String> CUSTOMS_CODE_LIST = List.of(
            "5301", "5303", "5304", "5306", "5303", "5308", "5309", "5314", "5315", "5316", "5317",
            "5319", "5320", "5321", "5338", "5339", "5341", "5345", "5348", "5349", "5352", "5354", "5356", "5357",
            "5358", "5302", "5305", "5318", "5355", "5307", "5340", "5353", "5303zyj"
    );

    static List<String> getCustomsCodeList() {
        return CUSTOMS_CODE_LIST;
    }


    // 定义未处理
    List<String> UNACTIVELIST = List.of(
            "0", "4", "5", "6"
    );

    static List<String> getUnActiveList() {
        return UNACTIVELIST;
    }

    // 定义已处理
    List<String> REACTIVELIST = List.of(
            "1", "3"
    );

    static List<String> getReActiveList() {
        return REACTIVELIST;
    }

    // 定义实体类型
    List<String> ENTITYTYPELIST = List.of(
            "太一", "孟德", "才裕"
    );

    static List<String> getEntityTypeList() {
        return ENTITYTYPELIST;
    }

}


