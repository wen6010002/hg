package cn.szhg.oa.controller;

import cn.szhg.oa.domain.entity.dflj.DfljTable;
import cn.szhg.oa.domain.entity.dflj.request.DfljTablePageQueryRequest;
import cn.szhg.oa.domain.enums.dflj.type.DfljTypeEnum;
import cn.szhg.oa.domain.service.dflj.DfljTableService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

/**
 * 档案流转表控制器
 * @author lichong
 * @since 2025-08-20
 */

@RestController
@RequestMapping("/dflj")
@RequiredArgsConstructor
public class DfljTableController {

    private final DfljTableService dfljTableService;

    /**
     * 党廉申请分页查询
     * @param request 分页查询请求参数
     * @return 分页结果
     */
    @GetMapping("/page")
    public Result<?> page(DfljTablePageQueryRequest request) {
        return Result.success(dfljTableService.queryPage(request));
    }

    public Result<?> pageforLianzheng(DfljTablePageQueryRequest request){
        return Result.success(dfljTableService.queryPageForLianzheng(request));
    }

    /**
     * 退回
     * @param id 档案流转记录ID
     * @return 退回结果
     */
    @PostMapping("/rollback")
    public Result<?> rollback(String id){
        return Result.success(dfljTableService.rollBack(id));
    }

    /**
     * 删除档案流转记录（仅草稿状态可删除）
     * @param id 记录ID
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable String id) {
        return Result.success(dfljTableService.deleteById(id));
    }

    /**
     * 查询所有调风链纪类型枚举
     * @return 类型列表
     */
    @GetMapping("/types")
    public Result<List<DfljTypeEnum>> getAllTypes() {
        List<DfljTypeEnum> typeList = Arrays.asList(DfljTypeEnum.values());
        return Result.success(typeList);
    }


    /**
     * todo 需要上传文件 然后读取表格数据
     * 批量导入档案流转记录
     * @return 类型列表
     */
    @GetMapping("/import")
    public Result<List<DfljTypeEnum>> importFile() {
        List<DfljTypeEnum> typeList = Arrays.asList(DfljTypeEnum.values());
        return Result.success(typeList);
    }


    /**
     *
     * 添加党风廉政意见申请
     * @return 类型列表
     */
    @GetMapping("/add")
    public Result<?> addDfljTable(@RequestBody DfljTable dfljTable) {
        return Result.success(dfljTableService.addDfljTable(dfljTable));
    }



    /**
     *
     * 修改党风廉政意见申请
     * @return 类型列表
     */
    @GetMapping("/update")
    public Result<?> updateDfljTable(DfljTable dfljTable) {
        return Result.success(dfljTableService.updateDfljTable(dfljTable));
    }


    /**
     *
     * 提交党风廉政意见申请
     * @return 类型列表
     */
    @GetMapping("/submit/{id}")
    public Result<?> submitDfljTable(@PathVariable String id) {
        return Result.success(dfljTableService.submitDfljTable(id));
    }


    /**
     *
     * 预览数据
     * @return 党廉数据
     */
    @GetMapping("/preview/{id}")
    public Result<?> previewDfljTable(@PathVariable String id) {
        return Result.success(dfljTableService.previewDfljTable(id));
    }

    /**
     *
     * 统计
     * @return 党廉数据
     */
    @GetMapping("/statistics")
    public Result<?> previewDfljTable(DfljTablePageQueryRequest request) {
        return Result.success(dfljTableService.statisticsDfljTable(request.getCreateTimeStart(),request.getCreateTimeEnd()));
    }


    /**
     *
     * 导出excel
     */
    @GetMapping("/export/data")
    public void exportDataDfljTable(DfljTablePageQueryRequest request) {
        dfljTableService.exportDataDfljTable(request);
    }


    /**
     *
     * 导出函文件
     */
    @GetMapping("/export/letter")
    public void exportLetterDfljTable(DfljTablePageQueryRequest request) {
        dfljTableService.exportLetterDfljTable(request);
    }
}
