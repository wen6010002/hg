package cn.szhg.smartbrain.modeling.controller.politics;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.LicenceSupervisionDataVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.politics.LicenceSupervisionRequestDto;
import cn.szhg.smartbrain.modeling.service.LicenceSupervisionService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.LicenceSupervisionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
@RequiredArgsConstructor
public class LicenceSupervisionController {

    private final LicenceSupervisionService licenceSupervisionService;


    /**
     * 出口管制许可证监督列表页
     * @return 出口管制许可证监督列表页数据
     */
    @PostMapping ("/queryLicenceSupervision")
    public ResponseEntity<Page<LicenceSupervisionVo>> queryLicenceSupervision(Page<LicenceSupervisionRequestDto> page, @Validated @RequestBody LicenceSupervisionRequestDto licenceSupervisionRequestDto) {
        return ResponseEntity.ok(licenceSupervisionService.queryLicenceSupervision(page,licenceSupervisionRequestDto));
    }


    /**
     *出口管制许可证监督顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getLicenceSupervisionTop")
    public ResponseEntity<DataTopVo> getLicenceSupervisionTop() {
        return ResponseEntity.ok(licenceSupervisionService.getLicenceSupervisionTop());
    }

    /**
     * 出口管制许可证监督详情页
     * @return 货运许可证统一回参
     */
    @PostMapping ("/queryLicenceSupervisionDetail")
    public ResponseEntity<CheckDetailResponseVo> queryLicenceSupervisionDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(licenceSupervisionService.queryLicenceSupervisionDetail(checkDetailRequestDto));
    }


    /**
     * 出口管制许可证监督详情-许可证信息
     * @return 货运许可证统一回参
     */
    @PostMapping ("/getLicenceSupervisionData")
    public ResponseEntity<List<LicenceSupervisionDataVo>> getLicenceSupervisionData(@RequestBody  CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(licenceSupervisionService.getLicenceSupervisionData(checkDetailRequestDto));
    }
}
