package cn.szhg.constants;

import java.util.List;

public interface EntityTypeConstants {
    // 定义实体类型
    List<String> ENTITYTYPELIST = List.of(
           "太一","孟德","才裕"
    );
     static List<String> getEntityTypeList() {
        return ENTITYTYPELIST;
    }


}

