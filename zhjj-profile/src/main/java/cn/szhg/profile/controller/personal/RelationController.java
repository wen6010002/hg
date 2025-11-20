package cn.szhg.profile.controller.personal;

import cn.szhg.profile.domain.service.personal.RelationService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 数字画像-人物关系
 *
 * @author jinwuang
 */
@RestController
@RequestMapping("/personal/relation")
@RequiredArgsConstructor
public class RelationController {

    private final RelationService relationService;

    /**
     * 数字画像-获取关系数量
     *
     * @param code 关号
     * @return 关系数量统计结果
     */
    @GetMapping("/getRelationNum")
    public Result<?> getRelationNum(String code) {
        return Result.success(relationService.getRelationNum(code));
    }

    /**
     * 数字画像-同乡关系图谱
     *
     * @param code 关号
     * @return 同乡关系图谱数据结果
     */
    @GetMapping("/getTownsMenInfo")
    public Result<?> getTownsMenInfo(String code) {
        return Result.success(relationService.getTownsmenInfo(code));
    }

    /**
     * 数字画像-同学关系图谱
     *
     * @param code 关号
     * @return 同学关系图谱数据结果
     */
    @GetMapping("/getClassMateInfo")
    public Result<?> getClassMateInfo(String code) {
        return Result.success(relationService.getClassMateInfo(code));
    }

    /**
     * 数字画像-同事单位关系图谱
     *
     * @param code 关号
     * @return 同事单位关系图谱数据结果
     */
    @GetMapping("/getColleagueUnit")
    public Result<?> getColleagueUnit(String code) {
        return Result.success(relationService.getColleagueUnit(code));
    }

    /**
     * 数字画像-亲属关系图谱
     *
     * @param code 关员编号
     * @return 亲属关系图谱数据结果
     */
    @GetMapping("/getRelativesInfo")
    public Result<?> getRelativesInfo(String code) {
        return Result.success(relationService.getRelativesInfo(code));
    }

    /**
     * 数字画像-同榜关系图谱
     *
     * @param code 关号
     * @return 同榜关系图谱数据结果
     */
    @GetMapping("/getSameMannerInfo")
    public Result<?> getSameMannerInfo(String code) {
        return Result.success(relationService.getSameMannerInfo(code));
    }

    /**
     * 数字画像-根据单位获得同事关系图谱
     *
     * @param code   关号
     * @param unitId 单位ID
     * @return 指定单位的同事关系图谱数据结果
     */
    @GetMapping("/getColleagueInfoByUnitId")
    public Result<?> getColleagueInfoByUnitId(String code, String unitId) {
        return Result.success(relationService.getColleagueInfoByUnitId(code, unitId));
    }

}
