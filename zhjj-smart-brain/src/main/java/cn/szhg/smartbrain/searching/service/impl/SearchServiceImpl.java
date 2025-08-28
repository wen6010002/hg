package cn.szhg.smartbrain.searching.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.szhg.api.customsbusiness.domain.entity.CompanyRel;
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
import cn.szhg.base.response.PageResponse;
import cn.szhg.smartbrain.searching.service.SearchService;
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
    public PageResponse<SearchManDetailVo> searchMan(SearchManDetailRequestDto searchManDetailRequestDto) {
        if (ObjectUtil.isNotNull(searchManDetailRequestDto.getCodeTs())
                || ObjectUtil.isNotNull(searchManDetailRequestDto.getGoodsName())){
            return checkFacadeService.manCheckDataList(searchManDetailRequestDto);
        }
        return checkFacadeService.manCheckData(searchManDetailRequestDto);
    }

    @Override
    public PageResponse<SearchMachineDetailVo> machineCode(SearchMachineDetailRequestDto searchManDetailRequestDto) {
        return checkFacadeService.machineCode(searchManDetailRequestDto);
    }

    @Override
    public PageResponse<SearchTrajectoryDetailVo> searchTrajectory(SearchTrajectoryDetailRequestDto searchTrajectoryDetailRequestDto) {
        return travelFacadeService.searchTrajectory(searchTrajectoryDetailRequestDto);
    }

    @Override
    public PageResponse<SearchLaneDetailVo> getLaneList(SearchLaneDetailRequestDto lane) {
        return travelFacadeService.getLaneList(lane);
    }

    @Override
    public PageResponse<CompanyRel> getCompanyInfos(CompanyRequestDto companyRequestDto) {
           return companyFacadeService.getCompanyInfos(companyRequestDto);
    }
}
