package cn.szhg.oa.controller.jdgz;


import cn.szhg.oa.domain.entity.jdgz.NormativeFile;
import cn.szhg.oa.domain.entity.jdgz.request.NormativeFilePageRequest;
import cn.szhg.oa.domain.service.jdgz.NormativeFileService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 规范性文件管理控制器
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/jdgz/normativeFile")
public class NormativeFileController {

    private final NormativeFileService normativeFileService;

    /**
     * 规范性文件-分页查询
     */
    @GetMapping("/page")
    public Result<?> queryPage(NormativeFilePageRequest request) {
        return Result.success(normativeFileService.queryPage(request));
    }

    /**
     * 规范性文件-字典详细信息
     *
     * @param id 主键
     */
    @GetMapping("/{id}")
    public Result<?> getInfo(@PathVariable("id") String id) {
        // TODO 获取预览地址和下载地址
        return Result.success(normativeFileService.getById(id));
    }

    /**
     * 规范性文件
     * 增加
     */
    @PostMapping("/add")
    public Result<?> add(@RequestBody NormativeFile normativeFile) {
        return Result.success(normativeFileService.saveInfo(normativeFile));
    }

    /**
     * 规范性文件
     * 修改
     */
    @PostMapping("/update")
    public Result<?> update(@RequestBody NormativeFile normativeFile) {
        return Result.success(normativeFileService.updateById(normativeFile));
    }

    /**
     * 规范性文件
     * 删除
     *
     * @param ids 主键串
     */
    @PostMapping("/delete/{ids}")
    public Result<?> delete(@PathVariable List<String> ids) {
        return Result.success(normativeFileService.removeByIds(ids));
    }

}
