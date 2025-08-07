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
     * @param page 分页参数
     * @param searchManDetailRequestDto 人工查验入参
     * @return 人工查验回参
     */
    Page<SearchManDetailVo> searchMan(Page<SearchManDetailRequestDto> page, SearchManDetailRequestDto searchManDetailRequestDto);

    /**
     * 机检查验
     * @param page 分页参数
     * @param searchManDetailRequestDto 机检查验入参
     * @return 机检查验回参
     */
    Page<SearchMachineDetailVo> machineCode(Page<SearchMachineDetailRequestDto> page,SearchMachineDetailRequestDto searchManDetailRequestDto);

    /**
     * 旅客轨迹
     * @param page 分页参数
     * @param searchTrajectoryDetailRequestDto 旅客轨迹入参
     * @return 旅客轨迹回参
     */
    Page<SearchTrajectoryDetailVo> searchTrajectory(Page<SearchTrajectoryDetailRequestDto> page, SearchTrajectoryDetailRequestDto searchTrajectoryDetailRequestDto);

    /**
     * 小车道监督
     * @param page 分页参数
     * @param lane 小车道监督入参
     * @return 小车道监督回参
     */
    Page<SearchLaneDetailVo> getLaneList(Page<SearchLaneDetailRequestDto> page,SearchLaneDetailRequestDto lane);

    /**
     * 企业信息
     * @param page 分页参数
     * @param companyRequestDto 企业信息入参
     * @return 企业信息出参
     */
    Page<CompanyRel> getCompanyInfos(Page<CompanyRequestDto> page, CompanyRequestDto companyRequestDto);
}
