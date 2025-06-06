package cn.szhg.smartbrain.modeling.controller.cross;


import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossGoodsDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponse;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.cross.CrossPrescriptionRequestDto;
import cn.szhg.smartbrain.modeling.service.CrossPrescriptionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossPrescriptionVo;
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
public class CrossPrescriptionController {

    @Autowired
    private CrossPrescriptionService crossPrescriptionService;


    /**
     * 电商查验时效列表页
     * @return
     */
    @PostMapping ("/queryCrossPrescription")
    public ResponseEntity<Page<CrossPrescriptionVo>> queryCrossPrescription(Page<CrossPrescriptionRequestDto> page, @Validated @RequestBody CrossPrescriptionRequestDto CrossPrescriptionRequestDto) {
        return ResponseEntity.ok(crossPrescriptionService.queryCrossPrescription(page,CrossPrescriptionRequestDto));
    }


    /**
     * 电商查验时效顶部数量统计
     * @return
     */
    @GetMapping ("/getCrossPrescriptionTop")
    public ResponseEntity<DataTopVo> getCrossPrescriptionTop() {
        return ResponseEntity.ok(crossPrescriptionService.getCrossPrescriptionTop());
    }

    /**
     * 电商查验时效详情页
     * @return
     */
    @PostMapping ("/queryCrossPrescriptionDetail")
    public ResponseEntity<CrossPrescriptionDetailResponse> queryCrossPrescriptionDetail(@RequestBody CrossDetailRequestDto crossDetailRequestDto) {
        return ResponseEntity.ok(crossPrescriptionService.queryCrossPrescriptionDetail(crossDetailRequestDto));
    }

    /**
     * 电商查验时效列表详情页
     * @return
     */
    @PostMapping ("/PageCrossPrescriptionDetail")
    public ResponseEntity<Page<CrossPrescriptionDetailResponseVo>> pageCrossPrescriptionDetail(Page<CrossDetailRequestDto> page,@RequestBody CrossDetailRequestDto crossDetailRequestDto) {
        return ResponseEntity.ok(crossPrescriptionService.pageCrossPrescriptionDetail(page,crossDetailRequestDto));
    }

    /**
     * 电商商品详情页
     * @return
     */
    @PostMapping ("/PageCrossGoodsDetail")
    public ResponseEntity<Page<CrossGoodsDetailResponseVo>> pageCrossGoodsDetail(Page<CrossDetailRequestDto> page, @RequestBody CrossDetailRequestDto crossDetailRequestDto) {
        return ResponseEntity.ok(crossPrescriptionService.pageCrossGoodsDetail(page,crossDetailRequestDto));
    }
}
