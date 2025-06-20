package cn.szhg.smartbrain.modeling.controller.cross;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.cross.CrossDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.cross.CrossFocusDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.cross.CrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.service.CrossBorderFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossBorderFocusVo;
import cn.szhg.smartbrain.modeling.vo.cross.overview.CrossCheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.mail.overview.MailCheckSplashedVo;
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
public class CrossBorderFocusController {

    @Autowired
    private CrossBorderFocusService crossBorderFocusService;


    /**
     * 电商查验集中度列表页
     * @return
     */
    @PostMapping ("/queryCrossBorderFocus")
    public ResponseEntity<Page<CrossBorderFocusVo>> queryCrossBorderFocus(Page<CrossBorderFocusRequestDto> page, @Validated @RequestBody CrossBorderFocusRequestDto CrossBorderFocusRequestDto) {
        return ResponseEntity.ok(crossBorderFocusService.queryCrossBorderFocus(page,CrossBorderFocusRequestDto));
    }


    /**
     * 电商查验集中度顶部数量统计
     * @return
     */
    @GetMapping ("/getCrossBorderFocusTop")
    public ResponseEntity<DataTopVo> getCrossBorderFocusTop() {
        return ResponseEntity.ok(crossBorderFocusService.getCrossBorderFocusTop());
    }

    /**
     * 电商查验集中度详情页
     * @return
     */
    @PostMapping ("/queryCrossBorderFocusDetail")
    public ResponseEntity<List<CrossFocusDetailResponseVo>> queryCrossBorderFocusDetail(@RequestBody CrossDetailRequestDto crossDetailRequestDto) {
        return ResponseEntity.ok(crossBorderFocusService.queryCrossBorderFocusDetail(crossDetailRequestDto));
    }

    /**
     * 跨境电商查验集中度总览页-查验分布散点
     * @return
     */
    @PostMapping ("/queryCrossBorderFocusSplashed")
    public ResponseEntity<CrossCheckSplashedVo> queryCrossBorderFocusSplashed(@RequestBody CrossDetailRequestDto crossDetailRequestDto) {
        return ResponseEntity.ok(crossBorderFocusService.queryCrossBorderFocusSplashed(crossDetailRequestDto));
    }
}
