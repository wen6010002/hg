package cn.szhg.smartbrain.searching.service;

import cn.szhg.api.customsbusiness.domain.entity.CompanyRel;
import cn.szhg.api.customsbusiness.dto.company.CompanyRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchLaneDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchMachineDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchManDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.search.SearchTrajectoryDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.search.SearchLaneDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchMachineDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchManDetailVo;
import cn.szhg.api.customsbusiness.vo.search.SearchTrajectoryDetailVo;
import cn.szhg.base.response.PageResponse;

public interface SearchService {
    /**
     * 人工查验
     * @param searchManDetailRequestDto 人工查验入参
     * @return 人工查验回参
     */
    PageResponse<SearchManDetailVo> searchMan(SearchManDetailRequestDto searchManDetailRequestDto);

    /**
     * 机检查验
     * @param searchManDetailRequestDto 机检查验入参
     * @return 机检查验回参
     */
    PageResponse<SearchMachineDetailVo> machineCode(SearchMachineDetailRequestDto searchManDetailRequestDto);

    /**
     * 旅客轨迹
     * @param searchTrajectoryDetailRequestDto 旅客轨迹入参
     * @return 旅客轨迹回参
     */
    PageResponse<SearchTrajectoryDetailVo> searchTrajectory(SearchTrajectoryDetailRequestDto searchTrajectoryDetailRequestDto);

    /**
     * 小车道监督
     * @param lane 小车道监督入参
     * @return 小车道监督回参
     */
    PageResponse<SearchLaneDetailVo> getLaneList(SearchLaneDetailRequestDto lane);

    /**
     * 企业信息
     * @param companyRequestDto 企业信息入参
     * @return 企业信息出参
     */
    PageResponse<CompanyRel> getCompanyInfos(CompanyRequestDto companyRequestDto);
}
