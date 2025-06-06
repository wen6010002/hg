package cn.szhg.smartbrain.modeling.controller.image;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.image.MachineRevertRequestDto;
import cn.szhg.smartbrain.modeling.service.MachineRevertService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineRevertDetailVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineRevertVo;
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
public class MachineRevertController {

    @Autowired
    private MachineRevertService machineRevertService;


    /**
     * 审像退改列表页
     * @return
     */
    @PostMapping ("/queryMachineRevert")
    public ResponseEntity<Page<MachineRevertVo>> queryMachineRevert(Page<MachineRevertRequestDto> page, @Validated @RequestBody MachineRevertRequestDto MachineRevertRequestDto) {
        return ResponseEntity.ok(machineRevertService.queryMachineRevert(page,MachineRevertRequestDto));
    }


    /**
     * 审像退改顶部数量统计
     * @return
     */
    @GetMapping ("/getMachineRevertTop")
    public ResponseEntity<DataTopVo> getMachineRevertTop() {
        return ResponseEntity.ok(machineRevertService.getMachineRevertTop());
    }


    /**
     * 审像退改详情页
     * @return
     */
    @PostMapping ("/queryMachineRevertDetail")
    public ResponseEntity<List<MachineRevertDetailVo>> queryMachineRevertDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(machineRevertService.queryMachineRevertDetail(checkDetailRequestDto.getId()));
    }
}
