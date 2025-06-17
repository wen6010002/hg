package cn.szhg.smartbrain.searching.service.impl;

import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.dto.search.SearchMachineDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchManDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.search.SearchMachineDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchManDetailVo;
import cn.szhg.smartbrain.searching.service.SearchService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class SearchServiceImpl implements SearchService {



    @Autowired
    private CheckFacadeService checkFacadeService;

    @Override
    public Page<SearchManDetailVo> searchMan(Page<SearchManDetailRequestDto> page, SearchManDetailRequestDto searchManDetailRequestDto) {
        if(searchManDetailRequestDto.getCodeTs()!=null||searchManDetailRequestDto.getGoodsName()!=null){
            Page<HeadManifestExam> page1=checkFacadeService.manCheckDataList(page,searchManDetailRequestDto);
            return CheckDetailConvertor.INSTANCE.mapCheckSearchDetailToVo(page1);
        }
        Page<HeadManifestExam> page1=checkFacadeService.manCheckData(page,searchManDetailRequestDto);
        return CheckDetailConvertor.INSTANCE.mapCheckSearchDetailToVo(page1);
    }

    @Override
    public Page<SearchMachineDetailVo> machineCode(Page<SearchMachineDetailRequestDto> page, SearchMachineDetailRequestDto searchManDetailRequestDto) {
        return CheckDetailConvertor.INSTANCE.mapCheckSearchMachineDetailToVo(checkFacadeService.machineCode(page,searchManDetailRequestDto));
    }
}
