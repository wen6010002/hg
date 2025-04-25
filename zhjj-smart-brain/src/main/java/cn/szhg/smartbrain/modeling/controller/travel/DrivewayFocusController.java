package cn.szhg.smartbrain.modeling.controller.travel;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.travel.DrivewayFocusRequestDto;
import cn.szhg.smartbrain.modeling.service.DrivewayFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.DrivewayFocusVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class DrivewayFocusController {

    @Autowired
    private DrivewayFocusService DrivewayFocusService;


    /**
     * 车道查验集中度列表页
     * @return
     */
    @PostMapping ("/queryDrivewayFocus")
    public ResponseEntity<Page<DrivewayFocusVo>> queryDrivewayFocus(Page<DrivewayFocusRequestDto> page, @Validated @RequestBody DrivewayFocusRequestDto DrivewayFocusRequestDto) {
        return ResponseEntity.ok(DrivewayFocusService.queryDrivewayFocus(page,DrivewayFocusRequestDto));
    }


    /**
     * 车道查验集中度顶部数量统计
     * @return
     */
    @GetMapping ("/getDrivewayFocusTop")
    public ResponseEntity<DataTopVo> getDrivewayFocusTop() {
        return ResponseEntity.ok(DrivewayFocusService.getDrivewayFocusTop());
    }
}
