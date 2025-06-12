package cn.szhg.smartbrain.modeling.controller.image;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.image.MachineReleaseContinuouslyRequestDto;
import cn.szhg.smartbrain.modeling.service.MachineReleaseContinuouslyService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyDetailVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineRevertDetailVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class MachineReleaseContinuouslyController {

    @Autowired
    private MachineReleaseContinuouslyService machineReleaseContinuouslyService;


    /**
     * 审像退改列表页
     * @return
     */
    @PostMapping ("/queryMachineReleaseContinuously")
    public ResponseEntity<Page<MachineReleaseContinuouslyVo>> queryMachineReleaseContinuously(Page<MachineReleaseContinuouslyRequestDto> page, @Validated @RequestBody MachineReleaseContinuouslyRequestDto MachineReleaseContinuouslyRequestDto) {
        return ResponseEntity.ok(machineReleaseContinuouslyService.queryMachineReleaseContinuously(page,MachineReleaseContinuouslyRequestDto));
    }


    /**
     * 审像退改顶部数量统计
     * @return
     */
    @GetMapping ("/getMachineReleaseContinuouslyTop")
    public ResponseEntity<DataTopVo> getMachineReleaseContinuouslyTop() {
        return ResponseEntity.ok(machineReleaseContinuouslyService.getMachineReleaseContinuouslyTop());
    }

    /**
     * 机检连续直放详情页
     * @return
     */
    @PostMapping ("/queryMachineReleaseContinuouslyDetail")
    public ResponseEntity<List<MachineReleaseContinuouslyDetailVo>> queryMachineReleaseContinuouslyDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(machineReleaseContinuouslyService.queryMachineReleaseContinuouslyDetail(checkDetailRequestDto.getId()));
    }
}
