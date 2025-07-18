package cn.szhg.smartbrain.modeling.controller.mail;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseLocalVo;
import cn.szhg.api.customsbusiness.vo.mail.MailDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.mail.MailFocusStatisticsVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.mail.MailCrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.service.MailCrossBorderFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.mail.MailCrossBorderFocusVo;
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
public class MailCrossBorderFocusController {

    @Autowired
    private MailCrossBorderFocusService mailCrossBorderFocusService;


    /**
     * 邮件查验集中度列表页
     * @return
     */
    @PostMapping ("/queryMailCrossBorderFocus")
    public ResponseEntity<Page<MailCrossBorderFocusVo>> queryMailCrossBorderFocus(Page<MailCrossBorderFocusRequestDto> page, @Validated @RequestBody MailCrossBorderFocusRequestDto MailCrossBorderFocusRequestDto) {
        return ResponseEntity.ok(mailCrossBorderFocusService.queryMailCrossBorderFocus(page,MailCrossBorderFocusRequestDto));
    }


    /**
     * 邮件查验集中度顶部数量统计
     * @return
     */
    @GetMapping ("/getMailCrossBorderFocusTop")
    public ResponseEntity<DataTopVo> getMailCrossBorderFocusTop() {
        return ResponseEntity.ok(mailCrossBorderFocusService.getMailCrossBorderFocusTop());
    }


    /**
     * 邮件查验集中度详情页
     * @return
     */
    @PostMapping ("/queryMailCrossBorderFocusDetail")
    public ResponseEntity<List<MailDetailResponseVo>> queryMailCrossBorderFocusDetail(@Validated @RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(mailCrossBorderFocusService.queryMailCrossBorderFocusDetail(checkDetailRequestDto));
    }

    /**
     * 邮件查验集中度总览页-查验/审批统计
     * @return
     */
    @PostMapping ("/queryMailFocusStatistics")
    public ResponseEntity<List<MailFocusStatisticsVo>> queryMailFocusStatistics(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(mailCrossBorderFocusService.queryMailFocusStatistics(checkDetailRequestDto));
    }

    /**
     * 邮件查验集中度总览页-查验分布散点
     * @return
     */
    @PostMapping ("/queryMailFocusSplashed")
    public ResponseEntity<MailCheckSplashedVo> queryMailFocusSplashed(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(mailCrossBorderFocusService.queryMailFocusSplashed(checkDetailRequestDto));
    }
}
