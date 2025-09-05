package cn.szhg.tduck.personnel.controller;

import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.service.mange.TreasureRelationService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;




@RequiredArgsConstructor
@RestController
@RequestMapping("/treasure/personnel")
public class PersonnelController {

    private final TreasureRelationService treasureRelationService;

    /**
     * 人员关系导入
     * @param fileList 文件列表
     * @return 人员信息
     */
    @Operation(summary = "人员关系导入")
    @PostMapping("/readRelationByExcel")
    public Result<?> readRelationByExcel(@RequestBody List<TreasureFileEntity> fileList){
        if(!(!fileList.isEmpty() && StrUtil.isNotBlank(fileList.getFirst().getCaseId()))){
            return Result.failed("需要携带专案id");
        }
        return Result.success(treasureRelationService.readRelationByExcel(fileList));
    }

//    /**
//     *  Census导入
//     * @param fileList 文件列表
//     * @return Census信息
//     */
//    @Operation(summary = "户籍关系导入")
//    @PostMapping("/readCenusByExcel")
//    public  Result<?> readCenusByExcel(@RequestBody List<TreasureFileEntity> fileList){
//        if(!(!fileList.isEmpty() && StrUtil.isNotBlank(fileList.getFirst().getCaseId()))){
//            return Result.failed("需要携带专案id");
//        }
//        return Result.success(treasureRelationService.readCenusByExcel(fileList));
//    }

}
