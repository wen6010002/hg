package cn.szhg.tduck.treasure.controller;

import cn.szhg.tduck.common.constant.CommonConstants;
import cn.szhg.tduck.common.util.PageUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.common.validator.group.AddGroup;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.treasure.entity.TreasureObjectEntity;
import cn.szhg.tduck.treasure.service.TreasureObjectService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 数据宝典-对象
 *
 * @author tduck
 * @since 2023-10-18 15:20:49
 */
@Tag(name = "关纪通-对象管理模块")
@RequiredArgsConstructor
@RestController
@RequestMapping("/treasure/object")
public class TreasureObjectController {

    private final TreasureObjectService treasureObjectService;

    /**
     * 查询数据宝典-对象列表
     */
    @Operation(summary = "分页查询数据宝典-对象列表")
    @GetMapping("/page")
    public Result<?> queryPage(Page<TreasureObjectEntity> page, TreasureObjectEntity treasureObject) {
        PageUtils.setPageOrderByParams(page, treasureObject.getParams());
        treasureObject.setDelFlag(CommonConstants.FLAG_NO).setCreateBy(SecurityUtils.getUserId());
        return Result.success(treasureObjectService.pageSelectObject(page, treasureObject));
    }

    /**
     * 获取数据宝典-对象详细信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取数据宝典-对象详细信息")
    @GetMapping(value = "/{id}")
    public Result<TreasureObjectEntity> getInfo(@PathVariable("id") String id) {
        return Result.success(treasureObjectService.getById(id));
    }

    /**
     * 新增数据宝典-对象
     */
    @Operation(summary = "新增数据宝典-对象")
    @Log(title = "数据宝典-对象管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public Result<Boolean> add(@Validated(AddGroup.class) @RequestBody TreasureObjectEntity treasureObject) {
        return Result.success(treasureObjectService.save(treasureObject));
    }

    /**
     * 修改数据宝典-对象
     */
    @Operation(summary = "修改数据宝典-对象")
    @Log(title = "数据宝典-对象管理", businessType = BusinessType.UPDATE)
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody TreasureObjectEntity treasureObject) {
        return Result.success(treasureObjectService.updateById(treasureObject));
    }

    /**
     * 删除数据宝典-对象
     *
     * @param ids 主键串
     */
    @Operation(summary = "删除数据宝典-对象")
    @Log(title = "数据宝典-对象管理", businessType = BusinessType.DELETE)
    @GetMapping("/delete/{ids}")
    public Result<Boolean> delete(@PathVariable("ids") List<String> ids) {
        return Result.success(treasureObjectService.removeByIds(ids));
    }
}
