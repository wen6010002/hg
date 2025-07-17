package cn.szhg.smartbrain.searching.controller;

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
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.searching.service.SearchService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 搜索引擎模块
 */
@RequestMapping("search")
@RestController
@RequiredArgsConstructor
public class SearchController {

    private final SearchService searchService;

    /**
     * 人工查验
     * @param page 分页参数
     * @param searchManDetailRequestDto 人工查验入参
     * @return 人工查验回参
     */
    @PostMapping("/searchAll")
    public ResponseEntity<Page<SearchManDetailVo>> searchMan(Page<SearchManDetailRequestDto> page, @RequestBody SearchManDetailRequestDto searchManDetailRequestDto){
        return ResponseEntity.ok(searchService.searchMan(page,searchManDetailRequestDto));
    }

    /**
     * 机检查验
     * @param page 分页参数
     * @param searchManDetailRequestDto 机检查验入参
     * @return 机检查验回参
     */
    @PostMapping("/instructionMac")
    public ResponseEntity<Page<SearchMachineDetailVo>> machineCode(Page<SearchMachineDetailRequestDto> page, @RequestBody SearchMachineDetailRequestDto searchManDetailRequestDto){
        return ResponseEntity.ok(searchService.machineCode(page,searchManDetailRequestDto));
    }

    /**
     * 旅客轨迹
     * @param page 分页参数
     * @param searchTrajectoryDetailRequestDto 旅客轨迹入参
     * @return 旅客轨迹回参
     */
    @PostMapping("/getTrajectory")
    public ResponseEntity<Page<SearchTrajectoryDetailVo>> searchTrajectory(Page<SearchTrajectoryDetailRequestDto> page, @RequestBody SearchTrajectoryDetailRequestDto searchTrajectoryDetailRequestDto){
        return ResponseEntity.ok(searchService.searchTrajectory(page,searchTrajectoryDetailRequestDto));
    }

    /**
     * 小车道监督
     * @param page 分页参数
     * @param lane 小车道监督入参
     * @return 小车道监督回参
     */
    @PostMapping("/getLaneList")
    public ResponseEntity<Page<SearchLaneDetailVo>> getLaneList(Page<SearchLaneDetailRequestDto> page, @RequestBody SearchLaneDetailRequestDto lane){
        return ResponseEntity.ok(searchService.getLaneList(page,lane));
    }

    /**
     * 企业信息
     * @param page 分页参数
     * @param companyRequestDto 企业信息入参
     * @return 企业信息出参
     */
    @PostMapping("/getCompanyInfos")
    public ResponseEntity<Page<CompanyRel>>  getCompanyInfos(Page<CompanyRequestDto> page, @RequestBody CompanyRequestDto companyRequestDto){
        return ResponseEntity.ok(searchService.getCompanyInfos(page,companyRequestDto));
    }


}
