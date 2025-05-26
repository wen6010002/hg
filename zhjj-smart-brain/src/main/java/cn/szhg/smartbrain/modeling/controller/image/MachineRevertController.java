package cn.szhg.smartbrain.modeling.controller.image;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.image.MachineRevertRequestDto;
import cn.szhg.smartbrain.modeling.service.MachineRevertService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineRevertVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class MachineRevertController {

    @Autowired
    private MachineRevertService MachineRevertService;


    /**
     * 审像退改列表页
     * @return
     */
    @PostMapping ("/queryMachineRevert")
    public ResponseEntity<Page<MachineRevertVo>> queryMachineRevert(Page<MachineRevertRequestDto> page, @Validated @RequestBody MachineRevertRequestDto MachineRevertRequestDto) {
        return ResponseEntity.ok(MachineRevertService.queryMachineRevert(page,MachineRevertRequestDto));
    }


    /**
     * 审像退改顶部数量统计
     * @return
     */
    @GetMapping ("/getMachineRevertTop")
    public ResponseEntity<DataTopVo> getMachineRevertTop() {
        return ResponseEntity.ok(MachineRevertService.getMachineRevertTop());
    }
}
