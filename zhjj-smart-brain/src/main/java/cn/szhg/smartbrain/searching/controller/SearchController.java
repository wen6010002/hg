package cn.szhg.smartbrain.searching.controller;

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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 搜索引擎模块
 */
@RequestMapping("search")
@RestController
public class SearchController {

    @Autowired
    private SearchService searchService;

    @PostMapping("/searchAll")
    public ResponseEntity<Page<SearchManDetailVo>> searchMan(Page<SearchManDetailRequestDto> page, @RequestBody SearchManDetailRequestDto searchManDetailRequestDto){
        return ResponseEntity.ok(searchService.searchMan(page,searchManDetailRequestDto));
    }


    @PostMapping("/instructionMac")
    public ResponseEntity<Page<SearchMachineDetailVo>> machineCode(Page<SearchMachineDetailRequestDto> page, @RequestBody SearchMachineDetailRequestDto searchManDetailRequestDto){
        return ResponseEntity.ok(searchService.machineCode(page,searchManDetailRequestDto));
    }

    @PostMapping("/getTrajectory")
    public ResponseEntity<Page<SearchTrajectoryDetailVo>> searchTrajectory(Page<SearchTrajectoryDetailRequestDto> page, @RequestBody SearchTrajectoryDetailRequestDto searchTrajectoryDetailRequestDto){
        return ResponseEntity.ok(searchService.searchTrajectory(page,searchTrajectoryDetailRequestDto));
    }

    @PostMapping("/getLaneList")
    public ResponseEntity<Page<SearchLaneDetailVo>> getLaneList(Page<SearchLaneDetailRequestDto> page, @RequestBody SearchLaneDetailRequestDto lane){
        return ResponseEntity.ok(searchService.getLaneList(page,lane));
    }
}
