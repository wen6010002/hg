package cn.szhg.smartbrain.searching.service.impl;

import cn.szhg.api.customsbusiness.dto.search.SearchManDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.search.SearchManDetailVo;
import cn.szhg.smartbrain.searching.infrastructure.mysql.mapper.SearchMapper;
import cn.szhg.smartbrain.searching.service.SearchService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class SearchServiceImpl implements SearchService {
    @Autowired
    private SearchMapper searchMapper;

    @Override
    public Page<SearchManDetailVo> searchMan(Page<SearchManDetailRequestDto> page, SearchManDetailRequestDto searchManDetailRequestDto) {
        if(searchManDetailRequestDto.getCodeTs()!=null||searchManDetailRequestDto.getGoodsName()!=null){
            return searchMapper.manCheckDataList(page,searchManDetailRequestDto);
        }
        return searchMapper.manCheckData(page,searchManDetailRequestDto);
    }
}
