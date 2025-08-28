package cn.szhg.smartbrain.modeling.controller.cross;


import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.cross.CrossGoodsDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponse;
import cn.szhg.api.customsbusiness.vo.cross.CrossPrescriptionDetailResponseVo;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.cross.CrossPrescriptionRequestDto;
import cn.szhg.smartbrain.modeling.service.CrossPrescriptionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossPrescriptionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;




/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
@RequiredArgsConstructor
public class CrossPrescriptionController {


    private final CrossPrescriptionService crossPrescriptionService;


    /**
     * 电商查验时效列表页
     * @return 电商查验时效分析模型回参
     */
    @PostMapping ("/queryCrossPrescription")
    public ResponseEntity<Page<CrossPrescriptionVo>> queryCrossPrescription(Page<CrossPrescriptionRequestDto> page, @Validated @RequestBody CrossPrescriptionRequestDto CrossPrescriptionRequestDto) {
        return ResponseEntity.ok(crossPrescriptionService.queryCrossPrescription(page,CrossPrescriptionRequestDto));
    }


    /**
     * 电商查验时效顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getCrossPrescriptionTop")
    public ResponseEntity<DataTopVo> getCrossPrescriptionTop() {
        return ResponseEntity.ok(crossPrescriptionService.getCrossPrescriptionTop());
    }

    /**
     * 电商查验时效详情页
     * @return 跨境电商查验时效详情回参
     */
    @PostMapping ("/queryCrossPrescriptionDetail")
    public ResponseEntity<CrossPrescriptionDetailResponse> queryCrossPrescriptionDetail(@RequestBody CrossDetailRequestDto crossDetailRequestDto) {
        return ResponseEntity.ok(crossPrescriptionService.queryCrossPrescriptionDetail(crossDetailRequestDto));
    }

    /**
     * 电商查验时效列表详情页
     * @return 跨境电商查验时效详情回参
     */
    @PostMapping ("/PageResponseCrossPrescriptionDetail")
    public ResponseEntity<PageResponse<CrossPrescriptionDetailResponseVo>> PageResponseCrossPrescriptionDetail(PageResponse<CrossDetailRequestDto> PageResponse,@RequestBody CrossDetailRequestDto crossDetailRequestDto) {
        return ResponseEntity.ok(crossPrescriptionService.PageResponseCrossPrescriptionDetail(PageResponse,crossDetailRequestDto));
    }

    /**
     * 电商商品详情页
     * @return 跨境电商查验时效详情回参
     */
    @PostMapping ("/PageResponseCrossGoodsDetail")
    public ResponseEntity<PageResponse<CrossGoodsDetailResponseVo>> PageResponseCrossGoodsDetail(PageResponse<CrossDetailRequestDto> PageResponse, @RequestBody CrossDetailRequestDto crossDetailRequestDto) {
        return ResponseEntity.ok(crossPrescriptionService.PageResponseCrossGoodsDetail(PageResponse,crossDetailRequestDto));
    }
}
