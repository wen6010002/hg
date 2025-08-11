package cn.szhg.smartbrain.searching.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.szhg.api.customsbusiness.domain.entity.CompanyRel;
import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.domain.entity.convertor.CheckDetailConvertor;
import cn.szhg.api.customsbusiness.domain.entity.convertor.TravelDetailConvertor;
import cn.szhg.api.customsbusiness.dto.company.CompanyRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchLaneDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchMachineDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchManDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchTrajectoryDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.service.CompanyFacadeService;
import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.api.customsbusiness.vo.search.SearchLaneDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchMachineDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchManDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchTrajectoryDetailVo;
import cn.szhg.smartbrain.searching.service.SearchService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class SearchServiceImpl implements SearchService {




    private final CheckFacadeService checkFacadeService;


    private final TravelFacadeService travelFacadeService;


    private final CompanyFacadeService companyFacadeService;

    @Override
    public Page<SearchManDetailVo> searchMan(Page<SearchManDetailRequestDto> page, SearchManDetailRequestDto searchManDetailRequestDto) {
        if (ObjectUtil.isNotNull(searchManDetailRequestDto.getCodeTs())
                || ObjectUtil.isNotNull(searchManDetailRequestDto.getGoodsName())){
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

    @Override
    public Page<SearchTrajectoryDetailVo> searchTrajectory(Page<SearchTrajectoryDetailRequestDto> page, SearchTrajectoryDetailRequestDto searchTrajectoryDetailRequestDto) {
        return TravelDetailConvertor.INSTANCE.mapCheckSearchTrajectoryDetailToVo(travelFacadeService.searchTrajectory(page,searchTrajectoryDetailRequestDto));
    }

    @Override
    public Page<SearchLaneDetailVo> getLaneList(Page<SearchLaneDetailRequestDto> page,SearchLaneDetailRequestDto lane) {
        return TravelDetailConvertor.INSTANCE.mapCheckSearchLaneDetailToVo(travelFacadeService.getLaneList(page,lane));
    }

    @Override
    public Page<CompanyRel> getCompanyInfos(Page<CompanyRequestDto> page, CompanyRequestDto companyRequestDto) {
           return companyFacadeService.getCompanyInfos(page,companyRequestDto);
    }
}
