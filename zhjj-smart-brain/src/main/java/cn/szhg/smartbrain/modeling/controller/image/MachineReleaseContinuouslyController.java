package cn.szhg.smartbrain.modeling.controller.image;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.image.MachineReleaseContinuouslyRequestDto;
import cn.szhg.smartbrain.modeling.service.MachineReleaseContinuouslyService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class MachineReleaseContinuouslyController {

    @Autowired
    private MachineReleaseContinuouslyService MachineReleaseContinuouslyService;


    /**
     * 审像退改列表页
     * @return
     */
    @PostMapping ("/queryMachineReleaseContinuously")
    public ResponseEntity<Page<MachineReleaseContinuouslyVo>> queryMachineReleaseContinuously(Page<MachineReleaseContinuouslyRequestDto> page, @Validated @RequestBody MachineReleaseContinuouslyRequestDto MachineReleaseContinuouslyRequestDto) {
        return ResponseEntity.ok(MachineReleaseContinuouslyService.queryMachineReleaseContinuously(page,MachineReleaseContinuouslyRequestDto));
    }


    /**
     * 审像退改顶部数量统计
     * @return
     */
    @GetMapping ("/getMachineReleaseContinuouslyTop")
    public ResponseEntity<DataTopVo> getMachineReleaseContinuouslyTop() {
        return ResponseEntity.ok(MachineReleaseContinuouslyService.getMachineReleaseContinuouslyTop());
    }
}
