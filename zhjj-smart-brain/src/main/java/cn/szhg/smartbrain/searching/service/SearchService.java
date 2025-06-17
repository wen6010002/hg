package cn.szhg.smartbrain.searching.service;

import cn.szhg.api.customsbusiness.dto.search.SearchManDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.search.SearchManDetailVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

public interface SearchService {

    Page<SearchManDetailVo> searchMan(Page<SearchManDetailRequestDto> page, SearchManDetailRequestDto searchManDetailRequestDto);
}
