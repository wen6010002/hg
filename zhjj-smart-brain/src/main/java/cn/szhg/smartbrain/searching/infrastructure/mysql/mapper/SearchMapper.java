package cn.szhg.smartbrain.searching.infrastructure.mysql.mapper;

import cn.szhg.api.customsbusiness.dto.search.SearchManDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.search.SearchManDetailVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SearchMapper {
    Page<SearchManDetailVo> manCheckDataList(Page<SearchManDetailRequestDto> page,@Param("dto") SearchManDetailRequestDto searchManDetailRequestDto);

    Page<SearchManDetailVo> manCheckData(Page<SearchManDetailRequestDto> page, SearchManDetailRequestDto searchManDetailRequestDto);
}
