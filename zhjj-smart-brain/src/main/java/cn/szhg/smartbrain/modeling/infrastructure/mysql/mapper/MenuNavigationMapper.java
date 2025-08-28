package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.vo.CustomsCodeVo;
import cn.szhg.smartbrain.modeling.vo.SysMenusVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface MenuNavigationMapper {
    List<String> getCustomsCodeList(@Param("userId") String userId);

    List<String> getPowerDataList(@Param("userId") String userId);

    List<SysMenusVo> getMenusAdmin(@Param("userId") String userId);

    List<SysMenusVo> getMenus(@Param("userId") String userId);

    @Select("SELECT count(1) FROM zhjj_analysis_result.${tableName} WHERE active = 0 AND customs_code IN (${customsCodeList})")
    int getUntreatedCount(@Param("tableName") String tableName, @Param("customsCodeList") String customsCodeList);

//    List<Map<String,String>> getTableNameByInfoIdMap(@Param("ids") List<String> ids);

    List<String> getMenusList();

    List<CustomsCodeVo> getCustoms();
}
