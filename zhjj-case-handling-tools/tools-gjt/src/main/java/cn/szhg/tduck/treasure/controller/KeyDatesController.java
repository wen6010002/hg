package cn.szhg.tduck.treasure.controller;



import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.treasure.service.KeyDatesService;
import cn.szhg.tduck.treasure.entity.KeyDatesEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 关纪通-重点日期管理
 *
 *
 */
@Tag(name = "关纪通-重点日期管理模块")
@RequiredArgsConstructor
@RestController
@RequestMapping("/keyDates")
public class KeyDatesController {

    private final KeyDatesService keyDatesService;



    @Operation(summary = "重点日期festivalname")
    @GetMapping("/name")
    public Result<?> getNames(){
        List<String> nameLists = keyDatesService.list().stream().map(KeyDatesEntity::getFestivalName).distinct().collect(Collectors.toList());

         return Result.success(nameLists);
    }






}
