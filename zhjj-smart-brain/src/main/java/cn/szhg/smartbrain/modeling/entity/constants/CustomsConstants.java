package cn.szhg.smartbrain.modeling.entity.constants;

import java.util.List;

public class CustomsConstants {
    // 定义海关代码列表为静态常量
    public static final List<String> CUSTOMS_CODE_LIST = List.of(
            "5301", "5303", "5304", "5306", "5303", "5308", "5309", "5314", "5315", "5316", "5317",
            "5319", "5320", "5321", "5338", "5339", "5341", "5345", "5348", "5349", "5352", "5354", "5356", "5357",
            "5358", "5302", "5305", "5318", "5355", "5307", "5340", "5353", "5303zyj"
    );
    // 提供一个静态方法返回海关代码列表
    public static List<String> getCustomsCodeList() {
        return CUSTOMS_CODE_LIST;
    }
}
