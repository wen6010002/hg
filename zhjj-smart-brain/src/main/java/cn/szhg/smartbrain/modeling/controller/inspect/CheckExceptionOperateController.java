package cn.szhg.smartbrain.modeling.controller.inspect;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.inspect.CheckExceptionOperateRequestDto;
import cn.szhg.smartbrain.modeling.service.CheckExceptionOperateService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.inspect.CheckExceptionOperateVo;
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
public class CheckExceptionOperateController {


    private final CheckExceptionOperateService checkExceptionOperateService;


    /**
     * 稽查异常操作列表页
     * @return 稽查异常操作模型回参
     */
    @PostMapping ("/queryCheckExceptionOperate")
    public ResponseEntity<Page<CheckExceptionOperateVo>> queryCheckExceptionOperate(Page<CheckExceptionOperateRequestDto> page, @Validated @RequestBody CheckExceptionOperateRequestDto CheckExceptionOperateRequestDto) {
        return ResponseEntity.ok(checkExceptionOperateService.queryCheckExceptionOperate(page,CheckExceptionOperateRequestDto));
    }


    /**
     * 稽查异常操作顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getCheckExceptionOperateTop")
    public ResponseEntity<DataTopVo> getCheckExceptionOperateTop() {
        return ResponseEntity.ok(checkExceptionOperateService.getCheckExceptionOperateTop());
    }
}
