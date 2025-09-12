package cn.szhg.smartbrain.largeScreen.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.largeScreen.vo.ClearCustomsDataVO;
import cn.szhg.smartbrain.largeScreen.vo.CustomsCluesVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ScreenCluesMapper {
    Integer getModelNumber();

    List<String> getTableNames();

    List<CustomsCluesVO> getCustomsClues(@Param("tableName") String tableName);

    ClearCustomsDataVO getClearData();
}
