package cn.szhg.smartbrain.searching.service;

import cn.szhg.api.customsbusiness.dto.search.SearchMachineDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchManDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.search.SearchMachineDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchManDetailVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface SearchService {

    Page<SearchManDetailVo> searchMan(Page<SearchManDetailRequestDto> page, SearchManDetailRequestDto searchManDetailRequestDto);

    Page<SearchMachineDetailVo> machineCode(Page<SearchMachineDetailRequestDto> page,SearchMachineDetailRequestDto searchManDetailRequestDto);
}
