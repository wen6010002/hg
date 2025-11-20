package cn.szhg.oa.controller.jdgz;

import cn.szhg.oa.domain.entity.jdgz.request.ZxjdPageRequest;
import cn.szhg.oa.domain.service.jdgz.SpecialSuperviseService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 监督工作-专项监督控制器
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/jdgz/zxjd")
public class SpecialSuperviseController {

    private final SpecialSuperviseService superviseService;

    /**
     * 专项监督立项页分页查询
     * @param request 请求条件
     * @return 分页结果
     */
    @GetMapping("/pageCreate")
    public Result<?> pageQueryCreate(ZxjdPageRequest request){
        return Result.success(superviseService.pageQueryCreate(request));
    }




}
