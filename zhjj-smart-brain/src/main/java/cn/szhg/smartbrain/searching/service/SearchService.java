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
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface SearchService {
    /**
     * 人工查验
     * @param page
     * @param searchManDetailRequestDto
     * @return
     */
    Page<SearchManDetailVo> searchMan(Page<SearchManDetailRequestDto> page, SearchManDetailRequestDto searchManDetailRequestDto);

    /**
     * 机器查验
     * @param page
     * @param searchManDetailRequestDto
     * @return
     */
    Page<SearchMachineDetailVo> machineCode(Page<SearchMachineDetailRequestDto> page,SearchMachineDetailRequestDto searchManDetailRequestDto);

    /**
     * 旅客轨迹
     * @param page
     * @param searchTrajectoryDetailRequestDto
     * @return
     */
    Page<SearchTrajectoryDetailVo> searchTrajectory(Page<SearchTrajectoryDetailRequestDto> page, SearchTrajectoryDetailRequestDto searchTrajectoryDetailRequestDto);

    /**
     * 小车道查询
     * @param page
     * @param lane
     * @return
     */
    Page<SearchLaneDetailVo> getLaneList(Page<SearchLaneDetailRequestDto> page,SearchLaneDetailRequestDto lane);

    /**
     * 企业信息查询
     * @param page
     * @param companyRequestDto
     * @return
     */
    Page<CompanyRel> getCompanyInfos(Page<CompanyRequestDto> page, CompanyRequestDto companyRequestDto);
}
