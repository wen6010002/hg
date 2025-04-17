package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.vo.CustomsCodeVo;
import cn.szhg.smartbrain.modeling.vo.SysMenusVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface MenuNavigationMapper {
    List<String> getCustomsCodeList(@Param("userId") String userId);

    List<String> getPowerDataList(@Param("userId") String userId);

    List<SysMenusVo> getMenusAdmin(@Param("userId") String userId);

    List<SysMenusVo> getMenus(@Param("userId") String userId);

    @Select("SELECT count(1) FROM zhjj_analysis_result.${tableName} WHERE active = '未处理' AND customs_code IN (${customsCodeList})")
    int getUntreatedCount(@Param("tableName") String tableName, @Param("customsCodeList") String customsCodeList);


    List<String> getMenusList();

    List<CustomsCodeVo> getCustoms();
}
