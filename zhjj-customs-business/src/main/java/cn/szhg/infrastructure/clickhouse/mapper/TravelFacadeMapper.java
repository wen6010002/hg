package cn.szhg.infrastructure.clickhouse.mapper;

import cn.szhg.api.customsbusiness.vo.GoodsCategoryVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface TravelFacadeMapper {


    String selectLicense(@Param("license") String license);

    List<GoodsCategoryVo> selectGoodsCategory();

}
