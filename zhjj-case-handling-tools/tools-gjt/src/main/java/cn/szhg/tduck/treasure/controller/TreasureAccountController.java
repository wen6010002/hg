package cn.szhg.tduck.treasure.controller;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.util.QueryWrapperUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.validator.group.AddGroup;
import cn.szhg.tduck.framework.excel.util.ExcelUtils;
import cn.szhg.tduck.framework.excel.util.RunExcelUtils;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.treasure.constants.enums.TreasureAccountEnum;
import cn.szhg.tduck.treasure.entity.manage.TreasureAccountEntity;
import cn.szhg.tduck.treasure.service.TreasureAccountService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


/**
 * 关纪通-银行账号管理
 *
 * @author tduck
 * @since 2024-03-25 14:05:53
 */
@Slf4j
@Tag(name = "关纪通-银行账号管理模块")
@RequiredArgsConstructor
@RestController
@RequestMapping("/treasure/account")
public class TreasureAccountController {

    private final TreasureAccountService treasureAccountService;

    /**
     * 查询关纪通-银行账号管理列表
     */
    @Operation(summary = "查询关纪通-银行账号管理列表")
    @GetMapping("/page")
    public Result<?> queryPage(Page<TreasureAccountEntity> page, TreasureAccountEntity treasureAccount) {
        return Result.success(treasureAccountService.page(page, QueryWrapperUtils.toSimpleQuery(treasureAccount)));
    }

    /**
     * 导出关纪通-银行账号管理列表
     */
    @Operation(summary = "导出关纪通-银行账号管理列表")
    @Log(title = "关纪通-银行账号管理", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public void export(TreasureAccountEntity treasureAccount) {
        List<TreasureAccountEntity> list = treasureAccountService.list(QueryWrapperUtils.toSimpleQuery(treasureAccount));
        ExcelUtils.exportExcel(list, "关纪通-银行账号管理数据", TreasureAccountEntity.class);
    }

    /**
     * 获取关纪通-银行账号管理详细信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取关纪通-银行账号管理详细信息")
    @GetMapping(value = "/{id}")
    public Result<TreasureAccountEntity> getInfo(@PathVariable("id") String id) {
        return Result.success(treasureAccountService.getById(id));
    }

    /**
     * 新增关纪通-银行账号管理
     */
    @Operation(summary = "新增关纪通-银行账号管理")
    @Log(title = "关纪通-银行账号管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public Result<Boolean> add(@Validated(AddGroup.class) @RequestBody TreasureAccountEntity treasureAccount) {

        return Result.success(treasureAccountService.saveByMyself(treasureAccount));
    }

    /**
     * 修改关纪通-银行账号管理
     */
    @Operation(summary = "修改关纪通-银行账号管理")
    @Log(title = "关纪通-银行账号管理", businessType = BusinessType.UPDATE)
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody TreasureAccountEntity treasureAccount) {
        return Result.success(treasureAccountService.updateByMyself(treasureAccount));
    }

    /**
     * 删除关纪通-银行账号管理
     *
     * @param ids 主键串
     */
    @Operation(summary = "删除关纪通-银行账号管理")
    @Log(title = "关纪通-银行账号管理", businessType = BusinessType.DELETE)
    @PostMapping("/delete/{ids}")
    public Result<Boolean> delete(@PathVariable("ids") List<String> ids) {
        return Result.success(treasureAccountService.removeByIds(ids));
    }

    /**
     * 导自动补全所有信息表的数据的名称和交易对手名称
     */
    @Operation(summary = "自动补全所有信息表的数据的名称和交易对手名称")
    @Log(title = "关纪通-银行账号管理", businessType = BusinessType.OTHER)
    @GetMapping("/complete/{id}")
    public Result<Boolean> completeDataName(@PathVariable("id") String id) {
        String allCase = "all";
        if (ObjectUtil.equals(id, allCase)) {
            return Result.success(treasureAccountService.handleCompleteInvalidNameData(null));
        } else {
            return Result.success(treasureAccountService.handleCompleteInvalidNameData(id));
        }
    }

    /**
     * 下载导入账号数据模板
     */
    @Operation(summary = "下载导入账号数据模板")
    @GetMapping("/importTemplate")
    public void importTemplate() {
        ExcelUtils.downloadTemplate("账号导入模板", "/template/accountImportTemplate.xlsx");
    }

    /**
     * 导入账号列表
     */
    @Operation(summary = "导入账号列表")
    @Log(title = "关纪通-银行账号管理", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public Result<?> upload(MultipartFile file) throws Exception {
        log.info("importData====>>>");
        if (file != null) {
            List<TreasureAccountEntity> uploadAccountList = RunExcelUtils.readMultipartFile(file, TreasureAccountEntity.class);
            log.info("importData ==>uploadAccountList.size={}", uploadAccountList.size());
            if (uploadAccountList.isEmpty()) {
                return Result.success(false, "导入的数据为空");
            }
            uploadAccountList = uploadAccountList.stream().filter(fItem -> ObjectUtil.isNotNull(fItem.getName())).collect(Collectors.toList());
            if (uploadAccountList.isEmpty()) {
                return Result.success(false, "导入的数据格式错误");
            }
            List<TreasureAccountEntity> existAccountList = treasureAccountService.list();
            log.info("importData ==>existAccountList.size={}", existAccountList.size());
            uploadAccountList.removeAll(existAccountList);
            log.info("importData ==>removeAllList.size={}", uploadAccountList.size());
            if (uploadAccountList.isEmpty()) {
                return Result.success(false, "导入的数据全部已存在");
            }
            Boolean result=true;
            for (TreasureAccountEntity treasureAccountEntity : uploadAccountList) {
                boolean success = treasureAccountService.saveByMyself(treasureAccountEntity);
                result = result && success;
            }
            return Result.success(result);
        }
        return Result.success(false, "导入的文件异常");
    }

    /**
     * 查询关纪通数据重复对比-银行账号管理列表数据
     */
    @Operation(summary = "查询关纪通数据重复对比-银行账号管理列表数据")
    @GetMapping("/page/compare")
    public Result<?> compare(Page<TreasureAccountEntity> page, TreasureAccountEntity treasureAccount) {
         String accountId = treasureAccount.getId();
         TreasureAccountEntity treasureAccountById = treasureAccountService.getById(accountId);
         String cardNumber = treasureAccountById.getCardNumber();
         String accountNumber = treasureAccountById.getAccountNumber();
         LambdaQueryWrapper<TreasureAccountEntity> wrapper = new LambdaQueryWrapper();
         wrapper
                .eq(StrUtil.isNotBlank(accountNumber),TreasureAccountEntity::getAccountNumber,accountNumber)
                .or().eq(StrUtil.isNotBlank(accountNumber),TreasureAccountEntity::getCardNumber,cardNumber);
         //先将Page对象中的record取出来,然后构造临时数据分页page
         Page<TreasureAccountEntity> AccountPage = treasureAccountService.page(page, wrapper);
         List<TreasureAccountEntity> records = AccountPage.getRecords();
         List<TreasureAccountEntity> newRecords=new ArrayList<>();
         newRecords.add(treasureAccountById);
         for (TreasureAccountEntity record : records){
             if (record.getId().equals(accountId)){
                 continue;
             }
             //判断账卡号重复设置临时数据
             if(ObjectUtil.isNotNull(record.getAccountNumber())&&ObjectUtil.isNotNull(record.getCardNumber())&&
             record.getAccountNumber().equals(accountNumber)&&record.getCardNumber().equals(cardNumber)){
                 record.setStatus(TreasureAccountEnum.ACCOUNT_REPEAT_ACCOUNT.getCode());
             }else if (ObjectUtil.isNotNull(record.getAccountNumber())&&record.getAccountNumber().equals(accountNumber)){
                 record.setStatus(TreasureAccountEnum.ACCOUNT_REPEAT.getCode());
             }else if (ObjectUtil.isNotNull(record.getCardNumber())&&record.getCardNumber().equals(cardNumber)){
                 record.setStatus(TreasureAccountEnum.ACCOUNT_DUPLICATE.getCode());
             }
             newRecords.add(record);
         }

         page.setRecords(newRecords);
         return Result.success(page);


    }



}
